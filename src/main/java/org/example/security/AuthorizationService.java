package org.example.security;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * Authorization service demonstrating role-based access control.
 * Follows Single Responsibility Principle by handling only authorization.
 */
public class AuthorizationService {
    
    /**
     * User roles enum following proper naming conventions.
     */
    public enum UserRole {
        ADMIN("Administrator", "Full system access"),
        MANAGER("Manager", "Can manage users and orders"),
        USER("User", "Basic user access"),
        GUEST("Guest", "Limited read-only access");
        
        private final String displayName;
        private final String description;
        
        UserRole(String displayName, String description) {
            this.displayName = displayName;
            this.description = description;
        }
        
        public String getDisplayName() {
            return displayName;
        }
        
        public String getDescription() {
            return description;
        }
    }
    
    /**
     * Permissions enum following proper naming conventions.
     */
    public enum Permission {
        READ_ORDERS("Read order information"),
        WRITE_ORDERS("Create and modify orders"),
        DELETE_ORDERS("Delete orders"),
        MANAGE_USERS("Manage user accounts"),
        VIEW_REPORTS("View system reports"),
        SYSTEM_ADMIN("Full system administration");
        
        private final String description;
        
        Permission(String description) {
            this.description = description;
        }
        
        public String getDescription() {
            return description;
        }
    }
    
    private final AuthenticationService authenticationService;
    
    public AuthorizationService(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }
    
    /**
     * Checks if a user has the required permission.
     * @param sessionToken The user's session token
     * @param permission The required permission
     * @return true if user has permission
     */
    public boolean hasPermission(String sessionToken, Permission permission) {
        if (!authenticationService.validateSession(sessionToken)) {
            return false;
        }
        
        // In a real implementation, we would retrieve user roles from a database
        // For this example, we'll use a simple mapping
        UserRole userRole = getUserRoleFromSession(sessionToken);
        Set<Permission> rolePermissions = getPermissionsForRole(userRole);
        
        return rolePermissions.contains(permission);
    }
    
    /**
     * Checks if a user has any of the specified permissions.
     * @param sessionToken The user's session token
     * @param permissions The permissions to check
     * @return true if user has any of the permissions
     */
    public boolean hasAnyPermission(String sessionToken, Permission... permissions) {
        for (Permission permission : permissions) {
            if (hasPermission(sessionToken, permission)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks if a user has all of the specified permissions.
     * @param sessionToken The user's session token
     * @param permissions The permissions to check
     * @return true if user has all permissions
     */
    public boolean hasAllPermissions(String sessionToken, Permission... permissions) {
        for (Permission permission : permissions) {
            if (!hasPermission(sessionToken, permission)) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Gets the role hierarchy level for comparison.
     * Higher number = higher privilege level.
     */
    private int getRoleLevel(UserRole role) {
        switch (role) {
            case ADMIN: return 4;
            case MANAGER: return 3;
            case USER: return 2;
            case GUEST: return 1;
            default: return 0;
        }
    }
    
    /**
     * Checks if a user can access another user's data.
     * @param sessionToken The requesting user's session token
     * @param targetUserId The target user ID
     * @return true if access is allowed
     */
    public boolean canAccessUserData(String sessionToken, String targetUserId) {
        if (!authenticationService.validateSession(sessionToken)) {
            return false;
        }
        
        UserRole userRole = getUserRoleFromSession(sessionToken);
        
        // Admin can access any user data
        if (userRole == UserRole.ADMIN) {
            return true;
        }
        
        // Manager can access user data but not other managers or admins
        if (userRole == UserRole.MANAGER) {
            UserRole targetRole = getUserRole(targetUserId);
            return targetRole == UserRole.USER || targetRole == UserRole.GUEST;
        }
        
        // Users can only access their own data
        String currentUserId = getUserIdFromSession(sessionToken);
        return currentUserId.equals(targetUserId);
    }
    
    // Helper methods - in a real implementation these would query a database
    
    private UserRole getUserRoleFromSession(String sessionToken) {
        // Simplified implementation - would retrieve from database
        return UserRole.USER; // Default for demo
    }
    
    private UserRole getUserRole(String userId) {
        // Simplified implementation - would retrieve from database
        return UserRole.USER; // Default for demo
    }
    
    private String getUserIdFromSession(String sessionToken) {
        // Simplified implementation - would retrieve from database
        return "user123"; // Default for demo
    }
    
    private Set<Permission> getPermissionsForRole(UserRole role) {
        switch (role) {
            case ADMIN:
                return new HashSet<>(Arrays.asList(Permission.values()));
            case MANAGER:
                return new HashSet<>(Arrays.asList(
                    Permission.READ_ORDERS,
                    Permission.WRITE_ORDERS,
                    Permission.MANAGE_USERS,
                    Permission.VIEW_REPORTS
                ));
            case USER:
                return new HashSet<>(Arrays.asList(
                    Permission.READ_ORDERS,
                    Permission.WRITE_ORDERS
                ));
            case GUEST:
                return new HashSet<>(Arrays.asList(
                    Permission.READ_ORDERS
                ));
            default:
                return new HashSet<>();
        }
    }
}
