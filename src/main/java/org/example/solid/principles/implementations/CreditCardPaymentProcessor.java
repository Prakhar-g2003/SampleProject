package org.example.solid.principles.implementations;

import org.example.solid.principles.abstractions.PaymentProcessor;

/**
 * Credit card payment processor implementation.
 * Follows Open/Closed Principle - open for extension, closed for modification.
 */
public class CreditCardPaymentProcessor extends PaymentProcessor {
    
    private static final double MAX_TRANSACTION_AMOUNT = 10000.00;
    private static final String[] SUPPORTED_CURRENCIES = {"USD", "EUR", "GBP"};
    
    public CreditCardPaymentProcessor(String merchantId, String apiKey) {
        super(merchantId, apiKey);
    }
    
    @Override
    public boolean processPayment(double amount, String currency, String cardNumber) {
        try {
            validatePaymentDetails(amount, currency);
            validateCardNumber(cardNumber);
            
            // Simulate payment processing
            boolean paymentSuccessful = simulatePaymentProcessing(amount, cardNumber);
            
            logTransaction("CREDIT_CARD_PAYMENT", amount, paymentSuccessful);
            return paymentSuccessful;
            
        } catch (Exception e) {
            System.err.println("Payment processing failed: " + e.getMessage());
            logTransaction("CREDIT_CARD_PAYMENT", amount, false);
            return false;
        }
    }
    
    @Override
    protected void validatePaymentDetails(double amount, String currency) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        
        if (amount > MAX_TRANSACTION_AMOUNT) {
            throw new IllegalArgumentException("Amount exceeds maximum transaction limit of $" + MAX_TRANSACTION_AMOUNT);
        }
        
        boolean currencySupported = false;
        for (String supportedCurrency : SUPPORTED_CURRENCIES) {
            if (supportedCurrency.equals(currency)) {
                currencySupported = true;
                break;
            }
        }
        
        if (!currencySupported) {
            throw new IllegalArgumentException("Currency not supported: " + currency);
        }
    }
    
    private void validateCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Card number cannot be null or empty");
        }
        
        // Remove spaces and dashes
        String cleanCardNumber = cardNumber.replaceAll("[\\s-]", "");
        
        if (!cleanCardNumber.matches("\\d{13,19}")) {
            throw new IllegalArgumentException("Invalid card number format");
        }
        
        // Basic Luhn algorithm check
        if (!isValidLuhn(cleanCardNumber)) {
            throw new IllegalArgumentException("Invalid card number (failed Luhn check)");
        }
    }
    
    private boolean isValidLuhn(String cardNumber) {
        int sum = 0;
        boolean alternate = false;
        
        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            int digit = Character.getNumericValue(cardNumber.charAt(i));
            
            if (alternate) {
                digit *= 2;
                if (digit > 9) {
                    digit = (digit % 10) + 1;
                }
            }
            
            sum += digit;
            alternate = !alternate;
        }
        
        return sum % 10 == 0;
    }
    
    private boolean simulatePaymentProcessing(double amount, String cardNumber) {
        // Simulate payment processing with 90% success rate
        return Math.random() > 0.1;
    }
}
