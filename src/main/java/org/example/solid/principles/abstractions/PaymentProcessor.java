package org.example.solid.principles.abstractions;

/**
 * Abstract base class for payment processors following Dependency Inversion Principle.
 * High-level modules should not depend on low-level modules.
 */
public abstract class PaymentProcessor {
    
    protected final String merchantId;
    protected final String apiKey;
    
    protected PaymentProcessor(String merchantId, String apiKey) {
        this.merchantId = validateMerchantId(merchantId);
        this.apiKey = validateApiKey(apiKey);
    }
    
    /**
     * Processes a payment transaction.
     * @param amount The amount to process
     * @param currency The currency code
     * @param cardNumber The payment card number (masked for security)
     * @return Transaction result
     */
    public abstract boolean processPayment(double amount, String currency, String cardNumber);
    
    /**
     * Validates payment details before processing.
     */
    protected abstract void validatePaymentDetails(double amount, String currency);
    
    /**
     * Logs transaction for audit purposes.
     */
    protected void logTransaction(String transactionType, double amount, boolean success) {
        System.out.println("AUDIT: " + transactionType + " of $" + amount + " - Status: " + (success ? "SUCCESS" : "FAILED"));
    }
    
    private String validateMerchantId(String merchantId) {
        if (merchantId == null || merchantId.trim().isEmpty()) {
            throw new IllegalArgumentException("Merchant ID cannot be null or empty");
        }
        return merchantId.trim();
    }
    
    private String validateApiKey(String apiKey) {
        if (apiKey == null || apiKey.length() < 16) {
            throw new IllegalArgumentException("API key must be at least 16 characters long");
        }
        return apiKey;
    }
}
