package main;

import model.*;
import service.*;

// Main class to demonstrate the POS System
// This class contains the main method and demonstrates all features of the system
public class Main {
    
    // Main method - entry point of the application
    public static void main(String[] args) {
        
        // Print welcome message and system header
        System.out.println("\n╔════════════════════════════════════════╗");
        // Print system title
        System.out.println("║   🛍️  MINI POS SYSTEM DEMONSTRATION   ║");
        // Print system description
        System.out.println("║  Multiple Payments & Notifications     ║");
        // Print footer line
        System.out.println("╚════════════════════════════════════════╝");
        
        // Create an instance of POSSystem to manage transactions
        POSSystem posSystem = new POSSystem();
        
        // Add multiple notification services to the system
        // This demonstrates polymorphism - different notification types work the same way
        
        // Add Email notification service
        posSystem.addNotificationService(new EmailNotification());
        
        // Add SMS notification service
        posSystem.addNotificationService(new SMSNotification());
        
        // Add Push notification service with a sample device token
        posSystem.addNotificationService(new PushNotification("firebase-token-abc123xyz789"));
        
        // ============================================================================
        // TRANSACTION 1: Cash Payment
        // ============================================================================
        
        // Create a CashPayment object for a cash transaction
        // Amount: $50, Received: $100 (customer will get $50 change)
        Payment cashPayment = new CashPayment(50.00, 100.00);
        
        // Process the cash payment with notifications to email and phone
        posSystem.processPayment(
            cashPayment,                    // Payment object
            "John Smith",                   // Customer name
            "Laptop",                       // Product description
            "john.smith@email.com"          // Notification recipient (also used for SMS)
        );
        
        // ============================================================================
        // TRANSACTION 2: E-Wallet Payment (PayPal)
        // ============================================================================
        
        // Create an EWalletPayment object for an e-wallet transaction
        // Using PayPal as the wallet provider
        Payment eWalletPayment = new EWalletPayment(75.50, "PayPal", "user@paypal.account");
        
        // Process the e-wallet payment with notifications
        posSystem.processPayment(
            eWalletPayment,                 // Payment object
            "Jane Doe",                     // Customer name
            "Monitor",                      // Product description
            "+1-555-123-4567"               // Notification recipient (valid phone number)
        );
        
        // ============================================================================
        // TRANSACTION 3: Bank Transfer Payment
        // ============================================================================
        
        // Create a BankTransferPayment object for a bank transfer
        // Bank: Chase, Account: 1234567890, Routing: 121000248
        Payment bankTransferPayment = new BankTransferPayment(
            125.00,                         // Amount to transfer
            "Chase Bank",                   // Bank name
            "1234567890",                   // Account number
            "121000248"                     // Routing number
        );
        
        // Process the bank transfer payment with notifications
        posSystem.processPayment(
            bankTransferPayment,            // Payment object
            "Michael Johnson",              // Customer name
            "Keyboard",                     // Product description
            "firebase-device-token-1a2b3c4d5e6f7g8h9i10j11k12l13m14n15o"  // Valid device token for push notification
        );
        
        // ============================================================================
        // TRANSACTION 4: Another Cash Payment (Testing different amounts)
        // ============================================================================
        
        // Create another CashPayment object with different amount
        Payment cashPayment2 = new CashPayment(30.00, 50.00);
        
        // Process this cash payment
        posSystem.processPayment(
            cashPayment2,                   // Payment object
            "Sarah Wilson",                 // Customer name
            "Mouse",                        // Product description
            "sarah.wilson@email.com"        // Notification recipient (email)
        );
        
        // ============================================================================
        // TRANSACTION 5: E-Wallet Payment (Apple Pay)
        // ============================================================================
        
        // Create another EWalletPayment using Apple Pay
        Payment eWalletPayment2 = new EWalletPayment(99.99, "Apple Pay", "user@icloud.com");
        
        // Process this e-wallet payment
        posSystem.processPayment(
            eWalletPayment2,                // Payment object
            "David Lee",                    // Customer name
            "USB Hub",                      // Product description
            "+1-555-987-6543"               // Valid phone number for SMS
        );
        
        // ============================================================================
        // TRANSACTION 6: Invalid Phone Number (Demonstrates error handling)
        // ============================================================================
        
        // Create a payment with an invalid phone number for SMS testing
        Payment eWalletPayment3 = new EWalletPayment(45.00, "Google Pay", "user@googlepay.com");
        
        // Process payment with invalid phone number to demonstrate validation
        // SMS notification will fail validation but won't stop the process
        posSystem.processPayment(
            eWalletPayment3,                // Payment object
            "Emma Brown",                   // Customer name
            "Webcam",                       // Product description
            "invalid-phone"                 // Invalid phone number for SMS
        );
        
        // ============================================================================
        // PRINT FINAL REPORT
        // ============================================================================
        
        // Print the complete transaction report with statistics
        // This demonstrates the transaction history storage feature
        posSystem.printReport();
        
        // Print summary statistics
        System.out.println("\n╔════════════════════════════════════════╗");
        // Print statistics header
        System.out.println("║          SYSTEM STATISTICS              ║");
        // Print separator
        System.out.println("╠════════════════════════════════════════╣");
        
        // Get and display payment methods used
        System.out.println("║ ✅ Payment Methods Demonstrated:        ║");
        // Print cash payment type
        System.out.println("║    - Cash Payment                       ║");
        // Print e-wallet payment type
        System.out.println("║    - E-Wallet Payment                   ║");
        // Print bank transfer payment type
        System.out.println("║    - Bank Transfer Payment              ║");
        
        // Print separator
        System.out.println("║                                         ║");
        
        // Get and display notification types used
        System.out.println("║ 📬 Notification Methods Demonstrated:   ║");
        // Print email notification type
        System.out.println("║    - Email Notification                 ║");
        // Print SMS notification type
        System.out.println("║    - SMS Notification                   ║");
        // Print push notification type
        System.out.println("║    - Push Notification                  ║");
        
        // Print separator
        System.out.println("║                                         ║");
        
        // Display features implemented
        System.out.println("║ ⭐ Features Implemented:                ║");
        // Print polymorphism feature
        System.out.println("║    ✓ Polymorphism (Payment types)       ║");
        // Print interfaces feature
        System.out.println("║    ✓ Interfaces (Notification)          ║");
        // Print abstract classes feature
        System.out.println("║    ✓ Abstract Classes (Payment)         ║");
        // Print separation of concerns feature
        System.out.println("║    ✓ Separation of Responsibilities     ║");
        // Print transaction ID feature
        System.out.println("║    ✓ Transaction IDs                    ║");
        // Print payment status feature
        System.out.println("║    ✓ Payment Status Tracking            ║");
        // Print exception handling feature
        System.out.println("║    ✓ Exception Handling                 ║");
        // Print transaction history feature
        System.out.println("║    ✓ Transaction History (List)         ║");
        
        // Print footer
        System.out.println("╚════════════════════════════════════════╝\n");
    }
}
