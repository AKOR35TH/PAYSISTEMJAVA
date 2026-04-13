package service;

// EmailNotification class implements the Notification interface
// This demonstrates implementation of interfaces and polymorphism
public class EmailNotification implements Notification {
    
    // Override the sendNotification method from Notification interface
    // This implements email-specific notification sending logic
    @Override
    public void sendNotification(String recipient, String message) {
        // Check if the recipient is valid for email notification
        if (isValidRecipient(recipient)) {
            // Simulate sending email by printing to console
            // In real system, this would use an email service like SMTP
            System.out.println("\n╔════════════════════════════════════════╗");
            // Display notification type header
            System.out.println("║ 📧 EMAIL NOTIFICATION SENT              ║");
            // Display separator line
            System.out.println("╠════════════════════════════════════════╣");
            // Display recipient email address
            System.out.println("║ To: " + String.format("%-31s", recipient) + " ║");
            // Display separator line
            System.out.println("╠════════════════════════════════════════╣");
            // Display email message content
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
            System.out.println("❌ Invalid email address: " + recipient);
        }
    }
    
    // Override the getNotificationType method from Notification interface
    // This returns the type of notification service
    @Override
    public String getNotificationType() {
        return "EMAIL";
    }
    
    // Override the isValidRecipient method from Notification interface
    // This validates if the email address is in correct format
    @Override
    public boolean isValidRecipient(String recipient) {
        // Check if recipient is not null and not empty
        if (recipient == null || recipient.isEmpty()) {
            // Return false if recipient is empty
            return false;
        }
        
        // Check if email contains @ symbol (basic email validation)
        if (!recipient.contains("@")) {
            // Return false if @ symbol is not found
            return false;
        }
        
        // Check if email contains a dot after @ symbol
        if (!recipient.contains(".")) {
            // Return false if dot is not found in domain
            return false;
        }
        
        // If all checks pass, return true
        return true;
    }
}
