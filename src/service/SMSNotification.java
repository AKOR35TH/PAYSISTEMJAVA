package service;

// SMSNotification class implements the Notification interface
// This demonstrates implementation of interfaces and polymorphism
public class SMSNotification implements Notification {
    
    // Override the sendNotification method from Notification interface
    // This implements SMS-specific notification sending logic
    @Override
    public void sendNotification(String recipient, String message) {
        // Check if the recipient is valid for SMS notification
        if (isValidRecipient(recipient)) {
            // Simulate sending SMS by printing to console
            // In real system, this would use an SMS gateway like Twilio
            System.out.println("\n╔════════════════════════════════════════╗");
            // Display notification type header
            System.out.println("║ 📱 SMS NOTIFICATION SENT                ║");
            // Display separator line
            System.out.println("╠════════════════════════════════════════╣");
            // Display recipient phone number
            System.out.println("║ To: " + String.format("%-31s", maskPhoneNumber(recipient)) + " ║");
            // Display separator line
            System.out.println("╠════════════════════════════════════════╣");
            // Display SMS message content (SMS messages are usually short)
            String truncatedMsg = message.length() > 36 ? message.substring(0, 36) : message;
            // Display the message
            System.out.println("║ " + String.format("%-36s", truncatedMsg) + " ║");
            // If message is longer than display width, show continuation
            if (message.length() > 36) {
                // Display remaining message on next line
                String remaining = message.substring(36);
                remaining = remaining.length() > 36 ? remaining.substring(0, 36) : remaining;
                System.out.println("║ " + String.format("%-36s", remaining) + " ║");
            }
            // Display footer line
            System.out.println("╚════════════════════════════════════════╝");
        } else {
            // If recipient is not valid, print error message
            System.out.println("❌ Invalid phone number: " + recipient);
        }
    }
    
    // Override the getNotificationType method from Notification interface
    // This returns the type of notification service
    @Override
    public String getNotificationType() {
        return "SMS";
    }
    
    // Override the isValidRecipient method from Notification interface
    // This validates if the phone number is in correct format
    @Override
    public boolean isValidRecipient(String recipient) {
        // Check if recipient is not null and not empty
        if (recipient == null || recipient.isEmpty()) {
            // Return false if recipient is empty
            return false;
        }
        
        // Remove all non-digit characters from phone number
        // This allows validation of different phone number formats
        String digitsOnly = recipient.replaceAll("[^0-9]", "");
        
        // Check if phone number has at least 10 digits (standard format)
        if (digitsOnly.length() < 10) {
            // Return false if phone number is too short
            return false;
        }
        
        // Check if phone number has at most 15 digits (international standard)
        if (digitsOnly.length() > 15) {
            // Return false if phone number is too long
            return false;
        }
        
        // If all checks pass, return true
        return true;
    }
    
    // Helper method to mask phone number for security and privacy
    // This shows only the last 4 digits of the phone number
    private String maskPhoneNumber(String phoneNumber) {
        // Remove all non-digit characters from phone number
        String digitsOnly = phoneNumber.replaceAll("[^0-9]", "");
        
        // Check if phone number has at least 4 digits to mask
        if (digitsOnly.length() >= 4) {
            // Get the last 4 digits of phone number
            String lastFour = digitsOnly.substring(digitsOnly.length() - 4);
            // Create masked version showing asterisks and last 4 digits
            return "+XXX-XXX-XX" + lastFour;
        }
        
        // If phone number is too short to mask, return all asterisks
        return "+XXXX-XXXX";
    }
}
