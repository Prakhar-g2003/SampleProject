package org.example.solid.principles.models;

import java.time.LocalDateTime;

/**
 * Order model class following proper naming conventions.
 * Immutable object for thread safety and security.
 */
public final class Order {
    
    private final long orderId;
    private final String customerEmail;
    private final double amount;
    private final String currency;
    private final String paymentDetails;
    private final LocalDateTime orderDate;
    private final OrderStatus status;
    
    public Order(long orderId, String customerEmail, double amount, 
                String currency, String paymentDetails) {
        this.orderId = orderId;
        this.customerEmail = customerEmail;
        this.amount = amount;
        this.currency = currency;
        this.paymentDetails = paymentDetails;
        this.orderDate = LocalDateTime.now();
        this.status = OrderStatus.PENDING;
    }
    
    // Private constructor for creating copies with different status
    private Order(long orderId, String customerEmail, double amount, 
                 String currency, String paymentDetails, 
                 LocalDateTime orderDate, OrderStatus status) {
        this.orderId = orderId;
        this.customerEmail = customerEmail;
        this.amount = amount;
        this.currency = currency;
        this.paymentDetails = paymentDetails;
        this.orderDate = orderDate;
        this.status = status;
    }
    
    public long getOrderId() {
        return orderId;
    }
    
    public String getCustomerEmail() {
        return customerEmail;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public String getCurrency() {
        return currency;
    }
    
    public String getPaymentDetails() {
        return paymentDetails;
    }
    
    public LocalDateTime getOrderDate() {
        return orderDate;
    }
    
    public OrderStatus getStatus() {
        return status;
    }
    
    /**
     * Creates a new Order with updated status (immutable pattern).
     */
    public Order withStatus(OrderStatus newStatus) {
        return new Order(orderId, customerEmail, amount, currency, 
                        paymentDetails, orderDate, newStatus);
    }
    
    @Override
    public String toString() {
        return String.format("Order{id=%d, customer='%s', amount=%.2f %s, status=%s, date=%s}", 
                           orderId, maskEmail(customerEmail), amount, currency, status, orderDate);
    }
    
    /**
     * Masks email for security in string representation.
     */
    private String maskEmail(String email) {
        if (email == null || email.length() <= 3) {
            return "***";
        }
        int atIndex = email.indexOf('@');
        if (atIndex <= 2) {
            return "***" + email.substring(atIndex);
        }
        return email.substring(0, 2) + "***" + email.substring(atIndex);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Order order = (Order) obj;
        return orderId == order.orderId;
    }
    
    @Override
    public int hashCode() {
        return Long.hashCode(orderId);
    }
}
