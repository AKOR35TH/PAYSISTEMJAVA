package model;

// EWalletPayment class extends Payment abstract class
// This implements e-wallet payment method - demonstration of different payment strategy
public class EWalletPayment extends Payment {
    
    // Instance variable to store the wallet provider name (e.g., "PayPal", "Apple Pay", "Google Pay")
    private String walletProvider;
    
    // Instance variable to store the wallet account identifier
    private String walletAccount;
    
    // Constructor to initialize EWalletPayment with amount, provider, and account
    // Calls the parent Payment constructor to initialize common properties
    public EWalletPayment(double amount, String walletProvider, String walletAccount) {
        super(amount);
        // Store the e-wallet provider name
        this.walletProvider = walletProvider;
        // Store the wallet account identifier
        this.walletAccount = walletAccount;
    }
    
    // Override the processPayment method from Payment abstract class
    // This implements the specific logic for processing e-wallet payments
    @Override
    public boolean processPayment() throws PaymentException {
        try {
            // Validate that wallet provider is not empty
            if (walletProvider == null || walletProvider.isEmpty()) {
                // If provider is not specified, throw an exception
                throw new PaymentException("Wallet provider must be specified");
            }
            
            // Validate that wallet account is not empty
            if (walletAccount == null || walletAccount.isEmpty()) {
                // If account is not specified, throw an exception
                throw new PaymentException("Wallet account must be specified");
            }
            
            // Simulate network communication with e-wallet server
            // In real system, this would involve API calls to payment gateway
            Thread.sleep(1000);
            
            // Simulate occasional payment failures (10% chance)
            // This demonstrates error handling in payment processing
            if (Math.random() < 0.1) {
                // If random check fails, update status to FAILED
                this.paymentStatus = "FAILED";
                // Throw exception indicating payment failure
                throw new PaymentException("E-wallet payment declined by provider");
            }
            
            // If payment is successful, update the status to SUCCESS
            this.paymentStatus = "SUCCESS";
            
            // Return true to indicate successful payment
            return true;
            
        } catch (InterruptedException e) {
            // If the processing was interrupted, update status to FAILED
            this.paymentStatus = "FAILED";
            // Throw a custom exception with the original error
            throw new PaymentException("E-wallet payment processing was interrupted", e);
        }
    }
    
    // Override the getPaymentMethod method to return the payment type
    // This is used to identify what payment method was used
    @Override
    public String getPaymentMethod() {
        return "E-Wallet Payment (" + walletProvider + ")";
    }
    
    // Getter method to retrieve the wallet provider name
    public String getWalletProvider() {
        return walletProvider;
    }
    
    // Getter method to retrieve the wallet account identifier
    public String getWalletAccount() {
        return walletAccount;
    }
    
    // Override toString to provide detailed e-wallet payment information
    // This includes the parent information plus e-wallet specific details
    @Override
    public String toString() {
        return super.toString() + ", EWallet{" +
                "provider='" + walletProvider + '\'' +
                ", account='" + walletAccount + '\'' +
                '}';
    }
}
