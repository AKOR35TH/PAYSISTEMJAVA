package service;

// PushNotification class implements the Notification interface
// This demonstrates implementation of interfaces and polymorphism
public class PushNotification implements Notification {
    
    // Instance variable to store the device token for push notifications
    private String deviceToken;
    
    // Constructor to initialize PushNotification with device token
    // Device token is required to send push notifications to specific devices
    public PushNotification(String deviceToken) {
        // Store the device token provided in constructor
        this.deviceToken = deviceToken;
    }
    
    // Override the sendNotification method from Notification interface
    // This implements push notification sending logic
    @Override
    public void sendNotification(String recipient, String message) {
        // Check if the recipient is valid for push notification
        if (isValidRecipient(recipient)) {
            // Simulate sending push notification by printing to console
            // In real system, this would use a push notification service like Firebase
            System.out.println("\n╔════════════════════════════════════════╗");
            // Display notification type header
            System.out.println("║ 🔔 PUSH NOTIFICATION SENT               ║");
            // Display separator line
            System.out.println("╠════════════════════════════════════════╣");
            // Display recipient device identifier
            System.out.println("║ Device: " + String.format("%-30s", maskDeviceToken(deviceToken)) + " ║");
            // Display separator line
            System.out.println("╠════════════════════════════════════════╣");
            // Display push notification message content
            System.out.println("║ " + String.format("%-36s", message.substring(0, Math.min(36, message.length()))) + " ║");
            // If message is longer than display width, show continuation
            if (message.length() > 36) {
                // Display remaining message on next line
                System.out.println("║ " + String.format("%-36s", message.substring(36)) + " ║");
            }
            // Display footer line
            System.out.println("╚════════════════════════════════════════╝");
        } else {
            // If recipient is not valid, print error message
            System.out.println("❌ Invalid device token: " + recipient);
        }
    }
    
    // Override the getNotificationType method from Notification interface
    // This returns the type of notification service
    @Override
    public String getNotificationType() {
        return "PUSH";
    }
    
    // Override the isValidRecipient method from Notification interface
    // This validates if the device token is in correct format
    @Override
    public boolean isValidRecipient(String recipient) {
        // Check if recipient is not null and not empty
        if (recipient == null || recipient.isEmpty()) {
            // Return false if recipient is empty
            return false;
        }
        
        // Check if device token has minimum length of 20 characters
        // Device tokens from Firebase and other services are usually very long
        if (recipient.length() < 20) {
            // Return false if token is too short
            return false;
        }
        
        // Check if device token only contains alphanumeric characters and hyphens
        // Valid device tokens should match this pattern
        if (!recipient.matches("[a-zA-Z0-9\\-:]+")) {
            // Return false if token contains invalid characters
            return false;
        }
        
        // If all checks pass, return true
        return true;
    }
    
    // Helper method to mask device token for security purposes
    // This shows only the beginning and end of the device token
    private String maskDeviceToken(String token) {
        // Check if token is long enough to mask (at least 16 characters)
        if (token != null && token.length() >= 16) {
            // Get first 8 characters of token
            String firstPart = token.substring(0, 8);
            // Get last 8 characters of token
            String lastPart = token.substring(token.length() - 8);
            // Create masked token showing first and last parts
            return firstPart + "..." + lastPart;
        }
        
        // If token is too short, return full token
        return token;
    }
}
