package org.example.solid.principles.interfaces;

/**
 * SMS notification service implementation.
 * Follows Single Responsibility Principle by handling only SMS notifications.
 */
public class SmsNotificationService implements NotificationService {
    
    private static final String PHONE_PATTERN = "^\\+?[1-9]\\d{1,14}$";
    
    @Override
    public void sendNotification(String recipient, String message) {
        validatePhoneNumber(recipient);
        System.out.println("Sending SMS to: " + maskSensitiveData(recipient));
        System.out.println("Message: " + message);
        // Actual SMS sending logic would go here
    }
    
    private void validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null || !phoneNumber.matches(PHONE_PATTERN)) {
            throw new IllegalArgumentException("Invalid phone number: " + phoneNumber);
        }
    }
    
    /**
     * Masks sensitive phone number data for security purposes.
     */
    private String maskSensitiveData(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.length() <= 4) {
            return "***";
        }
        return phoneNumber.substring(0, 3) + "***" + phoneNumber.substring(phoneNumber.length() - 2);
    }
}
