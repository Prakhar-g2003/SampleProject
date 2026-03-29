package org.example.solid.principles.models;

/**
 * Order status enum following proper naming conventions.
 * Type-safe enumeration for order states.
 */
public enum OrderStatus {
    
    /**
     * Order has been created but not yet processed.
     */
    PENDING("Order is pending processing"),
    
    /**
     * Order payment has been successfully processed.
     */
    COMPLETED("Order has been completed successfully"),
    
    /**
     * Order processing has failed.
     */
    FAILED("Order processing failed"),
    
    /**
     * Order has been cancelled.
     */
    CANCELLED("Order has been cancelled"),
    
    /**
     * Order is being processed.
     */
    PROCESSING("Order is currently being processed"),
    
    /**
     * Order has been refunded.
     */
    REFUNDED("Order has been refunded");
    
    private final String description;
    
    OrderStatus(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
    
    /**
     * Checks if the status represents a final state.
     */
    public boolean isFinalState() {
        return this == COMPLETED || this == FAILED || this == CANCELLED || this == REFUNDED;
    }
    
    /**
     * Checks if the status allows further processing.
     */
    public boolean allowsProcessing() {
        return this == PENDING || this == PROCESSING;
    }
}
