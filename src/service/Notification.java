package service;

// Interface that defines the contract for all notification types
// This demonstrates the use of interfaces and polymorphism
public interface Notification {
    
    // Abstract method that must be implemented by all notification service classes
    // Each notification type will have its own way of sending messages
    void sendNotification(String recipient, String message);
    
    // Abstract method to get the notification type/channel name
    // Useful for logging and identifying which channel was used
    String getNotificationType();
    
    // Abstract method to check if recipient is valid for this notification type
    // Different notification types may have different validation rules
    boolean isValidRecipient(String recipient);
}
