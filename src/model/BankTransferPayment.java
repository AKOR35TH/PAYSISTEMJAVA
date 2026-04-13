package model;

// BankTransferPayment class extends Payment abstract class
// This implements bank transfer payment method - demonstration of different payment strategy
public class BankTransferPayment extends Payment {
    
    // Instance variable to store the bank name
    private String bankName;
    
    // Instance variable to store the account number (masked for security)
    private String accountNumber;
    
    // Instance variable to store the routing number (for bank identification)
    private String routingNumber;
    
    // Constructor to initialize BankTransferPayment with payment details
    // Calls the parent Payment constructor to initialize common properties
    public BankTransferPayment(double amount, String bankName, String accountNumber, String routingNumber) {
        super(amount);
        // Store the bank name
        this.bankName = bankName;
        // Store the account number
        this.accountNumber = accountNumber;
        // Store the routing number for bank identification
        this.routingNumber = routingNumber;
    }
    
    // Override the processPayment method from Payment abstract class
    // This implements the specific logic for processing bank transfers
    @Override
    public boolean processPayment() throws PaymentException {
        try {
            // Validate that bank name is not empty
            if (bankName == null || bankName.isEmpty()) {
                // If bank name is not specified, throw an exception
                throw new PaymentException("Bank name must be specified");
            }
            
            // Validate that account number is not empty
            if (accountNumber == null || accountNumber.isEmpty()) {
                // If account number is not specified, throw an exception
                throw new PaymentException("Account number must be specified");
            }
            
            // Validate that routing number is not empty
            if (routingNumber == null || routingNumber.isEmpty()) {
                // If routing number is not specified, throw an exception
                throw new PaymentException("Routing number must be specified");
            }
            
            // Simulate bank verification process - takes longer than other methods
            // In real system, this would involve communication with bank servers
            Thread.sleep(1500);
            
            // Simulate occasional payment failures (5% chance for bank transfers)
            // This demonstrates error handling in payment processing
            if (Math.random() < 0.05) {
                // If random check fails, update status to FAILED
                this.paymentStatus = "FAILED";
                // Throw exception indicating payment failure
                throw new PaymentException("Bank transfer rejected due to verification failure");
            }
            
            // If payment is successful, update the status to SUCCESS
            this.paymentStatus = "SUCCESS";
            
            // Return true to indicate successful payment
            return true;
            
        } catch (InterruptedException e) {
            // If the processing was interrupted, update status to FAILED
            this.paymentStatus = "FAILED";
            // Throw a custom exception with the original error
            throw new PaymentException("Bank transfer processing was interrupted", e);
        }
    }
    
    // Override the getPaymentMethod method to return the payment type
    // This is used to identify what payment method was used
    @Override
    public String getPaymentMethod() {
        return "Bank Transfer (" + bankName + ")";
    }
    
    // Getter method to retrieve the bank name
    public String getBankName() {
        return bankName;
    }
    
    // Getter method to retrieve the account number
    public String getAccountNumber() {
        return accountNumber;
    }
    
    // Getter method to retrieve the routing number
    public String getRoutingNumber() {
        return routingNumber;
    }
    
    // Mask account number for security purposes (show only last 4 digits)
    // This is useful for displaying account information securely
    public String getMaskedAccountNumber() {
        // Check if account number is long enough to mask
        if (accountNumber.length() >= 4) {
            // Create masked version by replacing all but last 4 digits with asterisks
            String lastFour = accountNumber.substring(accountNumber.length() - 4);
            return "**** **** **** " + lastFour;
        }
        // If account number is too short, return all asterisks
        return "****";
    }
    
    // Override toString to provide detailed bank transfer payment information
    // This includes the parent information plus bank transfer specific details
    @Override
    public String toString() {
        return super.toString() + ", BankTransfer{" +
                "bankName='" + bankName + '\'' +
                ", accountNumber='" + getMaskedAccountNumber() + '\'' +
                ", routingNumber='" + routingNumber + '\'' +
                '}';
    }
}
