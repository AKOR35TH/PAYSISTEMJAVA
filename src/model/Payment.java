package model;

// Abstract class that defines the contract for all payment types
// This demonstrates the use of abstraction and polymorphism
public abstract class Payment {
    
    // Instance variables for storing payment information
    // Each payment method will have these base properties
    protected String transactionId;      // Unique identifier for each transaction
    protected double amount;             // Amount of money to be paid
    protected String paymentStatus;      // Status: SUCCESS or FAILED
    
    // Constructor to initialize payment with amount
    // This sets up the base payment object with required information
    public Payment(double amount) {
        this.amount = amount;
        // Generate a unique transaction ID using system time and random number
        this.transactionId = "TXN-" + System.currentTimeMillis() + "-" + (int)(Math.random() * 10000);
        // Initialize status as PENDING
        this.paymentStatus = "PENDING";
    }
    
    // Abstract method that must be implemented by all payment subclasses
    // Each payment type will have its own way of processing the payment
    public abstract boolean processPayment() throws PaymentException;
    
    // Abstract method to get payment method details
    // Useful for displaying what type of payment was used
    public abstract String getPaymentMethod();
    
    // Getter method to retrieve the transaction ID
    public String getTransactionId() {
        return transactionId;
    }
    
    // Getter method to retrieve the payment amount
    public double getAmount() {
        return amount;
    }
    
    // Getter method to retrieve the current payment status
    public String getPaymentStatus() {
        return paymentStatus;
    }
    
    // Setter method to update payment status
    // This is used when payment succeeds or fails
    public void setPaymentStatus(String status) {
        this.paymentStatus = status;
    }
    
    // toString method to provide a string representation of the payment
    // Useful for displaying payment information
    @Override
    public String toString() {
        return "Payment{" +
                "transactionId='" + transactionId + '\'' +
                ", amount=" + amount +
                ", paymentStatus='" + paymentStatus + '\'' +
                ", method='" + getPaymentMethod() + '\'' +
                '}';
    }
}
