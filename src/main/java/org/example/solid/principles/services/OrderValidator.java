package org.example.solid.principles.services;

/**
 * Order validator following Single Responsibility Principle.
 * Only responsible for validating order data.
 */
public class OrderValidator {
    
    private static final double MIN_ORDER_AMOUNT = 0.01;
    private static final double MAX_ORDER_AMOUNT = 50000.00;
    
    /**
     * Validates order data for business rules and security.
     * @param order The order to validate
     * @throws IllegalArgumentException if validation fails
     */
    public void validateOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        
        validateOrderId(order.getOrderId());
        validateAmount(order.getAmount());
        validateCurrency(order.getCurrency());
        validateCustomerEmail(order.getCustomerEmail());
        validatePaymentDetails(order.getPaymentDetails());
    }
    
    private void validateOrderId(long orderId) {
        if (orderId <= 0) {
            throw new IllegalArgumentException("Order ID must be positive");
        }
    }
    
    private void validateAmount(double amount) {
        if (amount < MIN_ORDER_AMOUNT) {
            throw new IllegalArgumentException("Order amount must be at least $" + MIN_ORDER_AMOUNT);
        }
        
        if (amount > MAX_ORDER_AMOUNT) {
            throw new IllegalArgumentException("Order amount cannot exceed $" + MAX_ORDER_AMOUNT);
        }
    }
    
    private void validateCurrency(String currency) {
        if (currency == null || currency.trim().isEmpty()) {
            throw new IllegalArgumentException("Currency cannot be null or empty");
        }
        
        if (currency.length() != 3) {
            throw new IllegalArgumentException("Currency must be a 3-letter ISO code");
        }
    }
    
    private void validateCustomerEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer email cannot be null or empty");
        }
        
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Invalid customer email format");
        }
    }
    
    private void validatePaymentDetails(String paymentDetails) {
        if (paymentDetails == null || paymentDetails.trim().isEmpty()) {
            throw new IllegalArgumentException("Payment details cannot be null or empty");
        }
        
        // Check for potential SQL injection patterns
        String[] dangerousPatterns = {"'", "\"", ";", "--", "/*", "*/", "xp_", "sp_"};
        for (String pattern : dangerousPatterns) {
            if (paymentDetails.toLowerCase().contains(pattern)) {
                throw new IllegalArgumentException("Payment details contain potentially dangerous characters");
            }
        }
    }
}
