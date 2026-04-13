package model;

// CashPayment class extends Payment abstract class
// This implements cash payment method - demonstration of inheritance and polymorphism
public class CashPayment extends Payment {
    
    // Instance variable to store the cash amount received from customer
    private double amountReceived;
    
    // Constructor to initialize CashPayment with amount and received cash
    // Calls the parent Payment constructor to initialize common properties
    public CashPayment(double amount, double amountReceived) {
        super(amount);
        // Store the amount of cash received from the customer
        this.amountReceived = amountReceived;
    }
    
    // Override the processPayment method from Payment abstract class
    // This implements the specific logic for processing cash payments
    @Override
    public boolean processPayment() throws PaymentException {
        try {
            // Check if the amount received is sufficient to cover the payment
            if (amountReceived < amount) {
                // If not enough cash, throw an exception with descriptive message
                throw new PaymentException("Insufficient cash! Amount needed: " + amount + 
                                         ", Amount received: " + amountReceived);
            }
            
            // Simulate processing delay for cash payment
            // In real system, this might involve physical handling of cash
            Thread.sleep(500);
            
            // If payment is successful, update the status to SUCCESS
            this.paymentStatus = "SUCCESS";
            
            // Return true to indicate successful payment
            return true;
            
        } catch (InterruptedException e) {
            // If the processing was interrupted, update status to FAILED
            this.paymentStatus = "FAILED";
            // Throw a custom exception with the original error
            throw new PaymentException("Cash payment processing was interrupted", e);
        }
    }
    
    // Override the getPaymentMethod method to return the payment type
    // This is used to identify what payment method was used
    @Override
    public String getPaymentMethod() {
        return "Cash Payment";
    }
    
    // Getter method to retrieve the amount of cash received
    public double getAmountReceived() {
        return amountReceived;
    }
    
    // Calculate and return the change amount (amount received minus payment amount)
    // This is useful for showing customer how much change they should receive
    public double getChange() {
        return amountReceived - amount;
    }
    
    // Override toString to provide detailed cash payment information
    // This includes the parent information plus cash-specific details
    @Override
    public String toString() {
        return super.toString() + ", Cash{" +
                "amountReceived=" + amountReceived +
                ", change=" + getChange() +
                '}';
    }
}
