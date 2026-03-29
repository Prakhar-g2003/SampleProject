package org.example;

import org.example.solid.principles.implementations.CreditCardPaymentProcessor;
import org.example.solid.principles.implementations.PayPalPaymentProcessor;
import org.example.solid.principles.interfaces.EmailNotificationService;
import org.example.solid.principles.interfaces.SmsNotificationService;
import org.example.solid.principles.models.Order;
import org.example.solid.principles.services.OrderService;
import org.example.solid.principles.services.OrderValidator;
import org.example.security.AuthenticationService;
import org.example.security.AuthorizationService;

/**
 * Main application demonstrating SOLID principles, security best practices,
 * and proper Java naming conventions.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SOLID Principles & Security Demo ===\n");
        
        // Demonstrate authentication and authorization
        demonstrateSecurityFeatures();
        
        // Demonstrate SOLID principles with order processing
        demonstrateSolidPrinciples();
        
        System.out.println("\n=== Demo completed successfully ===");
    }
    
    private static void demonstrateSecurityFeatures() {
        System.out.println("--- Security Features Demo ---");
        
        AuthenticationService authService = new AuthenticationService();
        AuthorizationService authorizationService = new AuthorizationService(authService);
        
        try {
            // Register users
            authService.registerUser("admin", "Admin@123!");
            authService.registerUser("john.doe", "Password123!");
            
            // Authenticate users
            String adminSession = authService.authenticateUser("admin", "Admin@123!");
            String userSession = authService.authenticateUser("john.doe", "Password123!");
            
            // Check permissions
            boolean canManageUsers = authorizationService.hasPermission(adminSession, 
                AuthorizationService.Permission.MANAGE_USERS);
            System.out.println("Admin can manage users: " + canManageUsers);
            
            boolean canSystemAdmin = authorizationService.hasPermission(userSession, 
                AuthorizationService.Permission.SYSTEM_ADMIN);
            System.out.println("Regular user can system admin: " + canSystemAdmin);
            
            // Logout
            authService.logoutUser(adminSession);
            authService.logoutUser(userSession);
            
        } catch (Exception e) {
            System.err.println("Security demo error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    private static void demonstrateSolidPrinciples() {
        System.out.println("--- SOLID Principles Demo ---");
        
        // Create payment processors (Dependency Inversion)
        CreditCardPaymentProcessor creditCardProcessor = new CreditCardPaymentProcessor(
            "merchant_123", "api_key_abcdef1234567890");
        PayPalPaymentProcessor payPalProcessor = new PayPalPaymentProcessor(
            "merchant_456", "api_key_xyz7890123456");
        
        // Create notification services (Interface Segregation)
        EmailNotificationService emailService = new EmailNotificationService();
        SmsNotificationService smsService = new SmsNotificationService();
        
        // Create order validator (Single Responsibility)
        OrderValidator orderValidator = new OrderValidator();
        
        // Create order service with dependencies (Dependency Inversion)
        OrderService orderService = new OrderService(creditCardProcessor, emailService, orderValidator);
        
        try {
            // Create orders
            Order order1 = new Order(1001, "customer@example.com", 299.99, 
                                   "USD", "4111111111111111");
            Order order2 = new Order(1002, "customer2@example.com", 149.50, 
                                   "EUR", "5500000000000004");
            
            // Process orders (Open/Closed - different processors, same interface)
            boolean result1 = orderService.processOrder(order1);
            System.out.println("Order 1001 processed: " + (result1 ? "SUCCESS" : "FAILED"));
            
            // Switch to PayPal processor for second order
            OrderService payPalOrderService = new OrderService(payPalProcessor, smsService, orderValidator);
            boolean result2 = payPalOrderService.processOrder(order2);
            System.out.println("Order 1002 processed: " + (result2 ? "SUCCESS" : "FAILED"));
            
            // Demonstrate Liskov Substitution
            demonstrateLiskovSubstitution(creditCardProcessor, payPalProcessor);
            
        } catch (Exception e) {
            System.err.println("Order processing error: " + e.getMessage());
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates Liskov Substitution Principle.
     * Both payment processors can be used interchangeably.
     */
    private static void demonstrateLiskovSubstitution(
            org.example.solid.principles.abstractions.PaymentProcessor processor1,
            org.example.solid.principles.abstractions.PaymentProcessor processor2) {
        
        System.out.println("Testing Liskov Substitution Principle:");
        
        // Both processors should behave consistently
        boolean result1 = processor1.processPayment(100.00, "USD", "4111111111111111");
        boolean result2 = processor2.processPayment(100.00, "USD", "test@example.com");
        
        System.out.println("Processor 1 result: " + result1);
        System.out.println("Processor 2 result: " + result2);
    }
}