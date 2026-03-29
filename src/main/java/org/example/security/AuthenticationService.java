package org.example.security;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * Authentication service demonstrating security best practices.
 * Follows Single Responsibility Principle by handling only authentication.
 */
public class AuthenticationService {
    
    private static final int SALT_LENGTH = 32;
    private static final int HASH_ITERATIONS = 10000;
    private static final long SESSION_TIMEOUT_MINUTES = 30;
    
    private final Map<String, UserSession> activeSessions = new HashMap<>();
    private final Map<String, String> userCredentials = new HashMap<>();
    private final SecureRandom secureRandom = new SecureRandom();
    
    /**
     * Registers a new user with secure password hashing.
     * @param username The username
     * @param password The plain text password
     * @return true if registration successful
     */
    public boolean registerUser(String username, String password) {
        if (username == null || password == null) {
            throw new IllegalArgumentException("Username and password cannot be null");
        }
        
        if (userCredentials.containsKey(username)) {
            throw new IllegalArgumentException("Username already exists");
        }
        
        if (!isValidPassword(password)) {
            throw new IllegalArgumentException("Password does not meet security requirements");
        }
        
        String salt = generateSalt();
        String hashedPassword = hashPassword(password, salt);
        String storedPassword = salt + ":" + hashedPassword;
        
        userCredentials.put(username, storedPassword);
        System.out.println("User registered successfully: " + username);
        return true;
    }
    
    /**
     * Authenticates a user and creates a session.
     * @param username The username
     * @param password The plain text password
     * @return Session token if authentication successful
     */
    public String authenticateUser(String username, String password) {
        if (username == null || password == null) {
            throw new IllegalArgumentException("Username and password cannot be null");
        }
        
        String storedPassword = userCredentials.get(username);
        if (storedPassword == null) {
            throw new IllegalArgumentException("Invalid username or password");
        }
        
        String[] parts = storedPassword.split(":");
        if (parts.length != 2) {
            throw new IllegalStateException("Invalid stored password format");
        }
        
        String salt = parts[0];
        String hashedPassword = parts[1];
        
        String computedHash = hashPassword(password, salt);
        if (!computedHash.equals(hashedPassword)) {
            throw new IllegalArgumentException("Invalid username or password");
        }
        
        // Create session
        String sessionToken = generateSessionToken();
        UserSession session = new UserSession(username, System.currentTimeMillis(), sessionToken);
        activeSessions.put(sessionToken, session);
        
        System.out.println("User authenticated successfully: " + username);
        return sessionToken;
    }
    
    /**
     * Validates a session token.
     * @param sessionToken The session token to validate
     * @return true if session is valid
     */
    public boolean validateSession(String sessionToken) {
        if (sessionToken == null) {
            return false;
        }
        
        UserSession session = activeSessions.get(sessionToken);
        if (session == null) {
            return false;
        }
        
        long currentTime = System.currentTimeMillis();
        long sessionAge = currentTime - session.getCreationTime();
        long timeoutMillis = TimeUnit.MINUTES.toMillis(SESSION_TIMEOUT_MINUTES);
        
        if (sessionAge > timeoutMillis) {
            activeSessions.remove(sessionToken);
            return false;
        }
        
        return true;
    }
    
    /**
     * Logs out a user by invalidating their session.
     * @param sessionToken The session token to invalidate
     */
    public void logoutUser(String sessionToken) {
        if (sessionToken != null) {
            UserSession session = activeSessions.remove(sessionToken);
            if (session != null) {
                System.out.println("User logged out: " + session.getUsername());
            }
        }
    }
    
    private String generateSalt() {
        byte[] salt = new byte[SALT_LENGTH];
        secureRandom.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
    
    private String hashPassword(String password, String salt) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            String saltedPassword = password + salt;
            
            for (int i = 0; i < HASH_ITERATIONS; i++) {
                saltedPassword = Base64.getEncoder().encodeToString(
                    digest.digest(saltedPassword.getBytes())
                );
            }
            
            return saltedPassword;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Hashing algorithm not available", e);
        }
    }
    
    private String generateSessionToken() {
        byte[] tokenBytes = new byte[32];
        secureRandom.nextBytes(tokenBytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(tokenBytes);
    }
    
    private boolean isValidPassword(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        
        return hasUpper && hasLower && hasDigit && hasSpecial;
    }
    
    /**
     * Inner class for user session management.
     */
    private static class UserSession {
        private final String username;
        private final long creationTime;
        private final String sessionToken;
        
        public UserSession(String username, long creationTime, String sessionToken) {
            this.username = username;
            this.creationTime = creationTime;
            this.sessionToken = sessionToken;
        }
        
        public String getUsername() {
            return username;
        }
        
        public long getCreationTime() {
            return creationTime;
        }
        
        public String getSessionToken() {
            return sessionToken;
        }
    }
}
