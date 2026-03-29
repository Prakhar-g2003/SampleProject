package org.example.solid.principles.services;

import org.example.solid.principles.abstractions.PaymentProcessor;
import org.example.solid.principles.interfaces.NotificationService;

/**
 * Order service demonstrating Dependency Inversion Principle.
 * Depends on abstractions, not concrete implementations.
 */
public class OrderService {
    
    private final PaymentProcessor paymentProcessor;
    private final NotificationService notificationService;
    private final OrderValidator orderValidator;
    
    public OrderService(PaymentProcessor paymentProcessor, 
                      NotificationService notificationService,
                      OrderValidator orderValidator) {
        this.paymentProcessor = paymentProcessor;
        this.notificationService = notificationService;
        this.orderValidator = orderValidator;
    }
    
    /**
     * Processes an order with payment and notification.
     * @param order The order to process
     * @return true if order was processed successfully
     */
    public boolean processOrder(Order order) {
        try {
            // Validate order
            orderValidator.validateOrder(order);
            
            // Process payment
            boolean paymentSuccessful = paymentProcessor.processPayment(
                order.getAmount(), 
                order.getCurrency(), 
                order.getPaymentDetails()
            );
            
            if (!paymentSuccessful) {
                return false;
            }
            
            // Send notification
            String notificationMessage = buildNotificationMessage(order);
            notificationService.sendNotification(order.getCustomerEmail(), notificationMessage);
            
            return true;
            
        } catch (Exception e) {
            System.err.println("Order processing failed: " + e.getMessage());
            return false;
        }
    }
    
    private String buildNotificationMessage(Order order) {
        return String.format("Order #%d processed successfully. Amount: $%.2f %s", 
                           order.getOrderId(), order.getAmount(), order.getCurrency());
    }
}
