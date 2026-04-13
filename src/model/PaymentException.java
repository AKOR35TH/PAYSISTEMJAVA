package model;

// Custom exception class for handling payment-related errors
// This extends Exception to provide specific error handling for payment operations
public class PaymentException extends Exception {
    
    // Constructor that accepts an error message
    // This allows us to create custom error messages for different payment failures
    public PaymentException(String message) {
        super(message);
    }
    
    // Constructor that accepts an error message and the original exception
    // This allows us to preserve the original exception for debugging purposes
    public PaymentException(String message, Throwable cause) {
        super(message, cause);
    }
}
