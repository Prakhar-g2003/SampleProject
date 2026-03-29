package org.example.solid.principles.interfaces;

/**
 * Email notification service implementation.
 * Follows Single Responsibility Principle by handling only email notifications.
 */
public class EmailNotificationService implements NotificationService {
    
    private static final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@(.+)$";
    
    @Override
    public void sendNotification(String recipient, String message) {
        validateEmail(recipient);
        System.out.println("Sending email to: " + maskSensitiveData(recipient));
        System.out.println("Message: " + message);
        // Actual email sending logic would go here
    }
    
    private void validateEmail(String email) {
        if (email == null || !email.matches(EMAIL_PATTERN)) {
            throw new IllegalArgumentException("Invalid email address: " + email);
        }
    }
    
    /**
     * Masks sensitive email data for security purposes.
     */
    private String maskSensitiveData(String email) {
        if (email == null || email.length() <= 3) {
            return "***";
        }
        int atIndex = email.indexOf('@');
        if (atIndex <= 2) {
            return "***" + email.substring(atIndex);
        }
        return email.substring(0, 2) + "***" + email.substring(atIndex);
    }
}
