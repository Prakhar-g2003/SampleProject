package org.example.solid.principles.implementations;

import org.example.solid.principles.abstractions.PaymentProcessor;

/**
 * PayPal payment processor implementation.
 * Follows Liskov Substitution Principle - can be substituted for PaymentProcessor.
 */
public class PayPalPaymentProcessor extends PaymentProcessor {
    
    private static final double MAX_TRANSACTION_AMOUNT = 5000.00;
    private static final String[] SUPPORTED_CURRENCIES = {"USD", "EUR", "GBP", "JPY"};
    
    public PayPalPaymentProcessor(String merchantId, String apiKey) {
        super(merchantId, apiKey);
    }
    
    @Override
    public boolean processPayment(double amount, String currency, String cardNumber) {
        try {
            validatePaymentDetails(amount, currency);
            validatePayPalAccount(cardNumber);
            
            // Simulate PayPal payment processing
            boolean paymentSuccessful = simulatePayPalProcessing(amount, cardNumber);
            
            logTransaction("PAYPAL_PAYMENT", amount, paymentSuccessful);
            return paymentSuccessful;
            
        } catch (Exception e) {
            System.err.println("PayPal payment processing failed: " + e.getMessage());
            logTransaction("PAYPAL_PAYMENT", amount, false);
            return false;
        }
    }
    
    @Override
    protected void validatePaymentDetails(double amount, String currency) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        
        if (amount > MAX_TRANSACTION_AMOUNT) {
            throw new IllegalArgumentException("Amount exceeds PayPal transaction limit of $" + MAX_TRANSACTION_AMOUNT);
        }
        
        boolean currencySupported = false;
        for (String supportedCurrency : SUPPORTED_CURRENCIES) {
            if (supportedCurrency.equals(currency)) {
                currencySupported = true;
                break;
            }
        }
        
        if (!currencySupported) {
            throw new IllegalArgumentException("Currency not supported by PayPal: " + currency);
        }
    }
    
    private void validatePayPalAccount(String accountEmail) {
        if (accountEmail == null || accountEmail.trim().isEmpty()) {
            throw new IllegalArgumentException("PayPal account email cannot be null or empty");
        }
        
        if (!accountEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Invalid PayPal account email format");
        }
    }
    
    private boolean simulatePayPalProcessing(double amount, String accountEmail) {
        // Simulate PayPal processing with 95% success rate
        return Math.random() > 0.05;
    }
}
