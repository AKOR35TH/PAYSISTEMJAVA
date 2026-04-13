package model;

import service.Notification;
import java.util.ArrayList;
import java.util.List;

// POSSystem class to manage the entire Point of Sale system
// This class orchestrates payment processing and notifications
public class POSSystem {
    
    // Instance variable to store transaction history
    private TransactionHistory transactionHistory;
    
    // List to store notification services for sending multiple notifications
    private List<Notification> notificationServices;
    
    // Constructor to initialize POSSystem
    // This sets up the transaction history and notification services
    public POSSystem() {
        // Initialize the transaction history to track all transactions
        this.transactionHistory = new TransactionHistory();
        
        // Initialize the notification services list
        this.notificationServices = new ArrayList<>();
    }
    
    // Method to add a notification service to the system
    // This allows the system to send notifications through multiple channels
    public void addNotificationService(Notification notification) {
        // Add the notification service to the list
        notificationServices.add(notification);
    }
    
    // Method to process a payment and send notifications
    // This is the main method that handles the complete payment flow
    public boolean processPayment(Payment payment, String customerName, 
                                 String productDescription, String notificationRecipient) {
        try {
            // Print separator for better console visibility
            System.out.println("\n" + "═".repeat(50));
            // Print processing message
            System.out.println("Processing Payment for: " + customerName);
            // Print payment method being used
            System.out.println("Payment Method: " + payment.getPaymentMethod());
            // Print amount
            System.out.println("Amount: $" + payment.getAmount());
            // Print separator line
            System.out.println("═".repeat(50));
            
            // Attempt to process the payment using polymorphism
            // The specific payment class's processPayment() method will be called
            boolean paymentProcessed = payment.processPayment();
            
            // If payment was processed successfully
            if (paymentProcessed) {
                // Create a new transaction record with payment details
                Transaction transaction = new Transaction(payment, customerName, productDescription);
                
                // Add the transaction to history
                transactionHistory.addTransaction(transaction);
                
                // Create a notification message with transaction details
                String message = "Payment received! Transaction ID: " + payment.getTransactionId();
                
                // Send notifications through all configured notification services
                // This demonstrates polymorphism - each service sends notification its own way
                for (Notification notification : notificationServices) {
                    // Call the sendNotification method on each service
                    // Each service implements the method differently
                    notification.sendNotification(notificationRecipient, message);
                }
                
                // Print success message
                System.out.println("\n✅ Payment processed successfully!");
                
                // Return true to indicate successful payment
                return true;
            } else {
                // If payment was not processed, print error message
                System.out.println("\n❌ Payment processing failed!");
                
                // Return false to indicate failed payment
                return false;
            }
            
        } catch (PaymentException e) {
            // Catch any payment-related exceptions
            // Print error message with exception details
            System.out.println("\n❌ Payment Exception: " + e.getMessage());
            
            // Update payment status to FAILED
            payment.setPaymentStatus("FAILED");
            
            // Create a transaction record even for failed payment (for audit purposes)
            Transaction transaction = new Transaction(payment, customerName, productDescription);
            
            // Add the failed transaction to history
            transactionHistory.addTransaction(transaction);
            
            // Send failure notification through all configured services
            String failureMessage = "Payment failed! Transaction ID: " + payment.getTransactionId() + 
                                  " Error: " + e.getMessage();
            
            // Loop through all notification services
            for (Notification notification : notificationServices) {
                // Send failure notification
                notification.sendNotification(notificationRecipient, failureMessage);
            }
            
            // Return false to indicate payment failure
            return false;
        }
    }
    
    // Getter method to retrieve the transaction history
    // This allows access to all recorded transactions
    public TransactionHistory getTransactionHistory() {
        return transactionHistory;
    }
    
    // Method to print the complete transaction report
    // This shows all transactions and summary statistics
    public void printReport() {
        // Call the transaction history's print report method
        transactionHistory.printTransactionReport();
    }
}
