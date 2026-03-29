package org.example.solid.principles.interfaces;

/**
 * Interface for notification services following Interface Segregation Principle.
 * Each interface has a single responsibility.
 */
public interface NotificationService {
    void sendNotification(String recipient, String message);
}
