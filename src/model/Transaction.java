package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Transaction class to represent a complete transaction record
// This class stores all information about a transaction including payment and status
public class Transaction {
    
    // Instance variables to store transaction information
    private Payment payment;                     // The payment object associated with this transaction
    private String customerName;                 // Name of the customer making the purchase
    private String productDescription;           // Description of product/service purchased
    private LocalDateTime transactionDateTime;   // Date and time when transaction occurred
    
    // Constructor to initialize Transaction with required information
    // This creates a new transaction record with all necessary details
    public Transaction(Payment payment, String customerName, String productDescription) {
        // Store the payment object
        this.payment = payment;
        // Store the customer name
        this.customerName = customerName;
        // Store the product description
        this.productDescription = productDescription;
        // Record the current date and time when transaction is created
        this.transactionDateTime = LocalDateTime.now();
    }
    
    // Getter method to retrieve the associated payment object
    public Payment getPayment() {
        return payment;
    }
    
    // Getter method to retrieve the customer name
    public String getCustomerName() {
        return customerName;
    }
    
    // Getter method to retrieve the product description
    public String getProductDescription() {
        return productDescription;
    }
    
    // Getter method to retrieve the transaction date and time
    public LocalDateTime getTransactionDateTime() {
        return transactionDateTime;
    }
    
    // Get the transaction ID from the associated payment object
    // This delegates to the payment's transaction ID
    public String getTransactionId() {
        return payment.getTransactionId();
    }
    
    // Get the payment status from the associated payment object
    // This delegates to the payment's status
    public String getPaymentStatus() {
        return payment.getPaymentStatus();
    }
    
    // Format transaction date and time for display
    // This provides a human-readable format of the transaction time
    public String getFormattedDateTime() {
        // Create a formatter for the date and time
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        // Format the date/time and return as string
        return transactionDateTime.format(formatter);
    }
    
    // Override toString to provide a detailed transaction summary
    // This includes all important transaction information
    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId='" + getTransactionId() + '\'' +
                ", customerName='" + customerName + '\'' +
                ", productDescription='" + productDescription + '\'' +
                ", amount=" + payment.getAmount() +
                ", paymentMethod='" + payment.getPaymentMethod() + '\'' +
                ", status='" + getPaymentStatus() + '\'' +
                ", dateTime='" + getFormattedDateTime() + '\'' +
                '}';
    }
}
