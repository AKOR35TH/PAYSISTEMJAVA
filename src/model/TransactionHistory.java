package model;

import java.util.ArrayList;
import java.util.List;

// TransactionHistory class to manage and store all transactions
// This class maintains a list of all transactions for record keeping and reporting
public class TransactionHistory {
    
    // List to store all transaction records
    // This uses ArrayList which dynamically grows as transactions are added
    private List<Transaction> transactions;
    
    // Constructor to initialize TransactionHistory
    // This creates an empty list to store transaction records
    public TransactionHistory() {
        // Initialize the ArrayList to store transactions
        this.transactions = new ArrayList<>();
    }
    
    // Method to add a new transaction to the history
    // This is called after a successful payment
    public void addTransaction(Transaction transaction) {
        // Add the transaction to the list
        transactions.add(transaction);
        // Print confirmation message to console
        System.out.println("✅ Transaction recorded: " + transaction.getTransactionId());
    }
    
    // Method to retrieve all transactions from history
    // This returns a copy of the transaction list for safety
    public List<Transaction> getAllTransactions() {
        // Return a copy of the transactions list to prevent external modification
        return new ArrayList<>(transactions);
    }
    
    // Method to get the total number of transactions
    // This is useful for statistics and reporting
    public int getTotalTransactions() {
        // Return the size of the transactions list
        return transactions.size();
    }
    
    // Method to get the total amount of all successful transactions
    // This is useful for revenue calculation
    public double getTotalAmount() {
        // Initialize accumulator variable for total amount
        double total = 0;
        
        // Loop through all transactions in the history
        for (Transaction transaction : transactions) {
            // Check if the transaction was successful
            if ("SUCCESS".equals(transaction.getPaymentStatus())) {
                // Add the successful transaction amount to total
                total += transaction.getPayment().getAmount();
            }
        }
        
        // Return the total amount of all successful transactions
        return total;
    }
    
    // Method to get the total amount of failed transactions
    // This is useful for identifying problem areas
    public double getTotalFailedAmount() {
        // Initialize accumulator variable for failed amount
        double total = 0;
        
        // Loop through all transactions in the history
        for (Transaction transaction : transactions) {
            // Check if the transaction failed
            if ("FAILED".equals(transaction.getPaymentStatus())) {
                // Add the failed transaction amount to total
                total += transaction.getPayment().getAmount();
            }
        }
        
        // Return the total amount of all failed transactions
        return total;
    }
    
    // Method to count successful transactions
    // This is useful for success rate calculation
    public int getSuccessfulTransactions() {
        // Initialize counter for successful transactions
        int count = 0;
        
        // Loop through all transactions in the history
        for (Transaction transaction : transactions) {
            // Check if the transaction was successful
            if ("SUCCESS".equals(transaction.getPaymentStatus())) {
                // Increment the success counter
                count++;
            }
        }
        
        // Return the count of successful transactions
        return count;
    }
    
    // Method to count failed transactions
    // This is useful for identifying and tracking payment issues
    public int getFailedTransactions() {
        // Initialize counter for failed transactions
        int count = 0;
        
        // Loop through all transactions in the history
        for (Transaction transaction : transactions) {
            // Check if the transaction failed
            if ("FAILED".equals(transaction.getPaymentStatus())) {
                // Increment the failure counter
                count++;
            }
        }
        
        // Return the count of failed transactions
        return count;
    }
    
    // Method to retrieve a specific transaction by its ID
    // This is useful for looking up specific transaction details
    public Transaction getTransactionById(String transactionId) {
        // Loop through all transactions in the history
        for (Transaction transaction : transactions) {
            // Check if this transaction matches the requested ID
            if (transaction.getTransactionId().equals(transactionId)) {
                // Return the matching transaction
                return transaction;
            }
        }
        
        // Return null if no transaction with that ID is found
        return null;
    }
    
    // Method to print a summary report of all transactions
    // This provides a formatted output of transaction history
    public void printTransactionReport() {
        // Print header for the report
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        // Print report title
        System.out.println("║           TRANSACTION HISTORY REPORT                    ║");
        // Print separator line
        System.out.println("╠════════════════════════════════════════════════════════╣");
        // Print total transactions count
        System.out.println("║ Total Transactions: " + String.format("%-34s", getTotalTransactions()) + "║");
        // Print successful transactions count
        System.out.println("║ Successful: " + String.format("%-42s", getSuccessfulTransactions()) + "║");
        // Print failed transactions count
        System.out.println("║ Failed: " + String.format("%-45s", getFailedTransactions()) + "║");
        // Print separator line
        System.out.println("╠════════════════════════════════════════════════════════╣");
        // Print total revenue from successful transactions
        System.out.println("║ Total Revenue: $" + String.format("%-40.2f", getTotalAmount()) + "║");
        // Print total amount from failed transactions
        System.out.println("║ Failed Attempts: $" + String.format("%-37.2f", getTotalFailedAmount()) + "║");
        // Print footer line
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        // Print detailed transaction list if there are transactions
        if (!transactions.isEmpty()) {
            // Print header for detailed list
            System.out.println("\n📋 DETAILED TRANSACTIONS:");
            // Initialize transaction counter for numbering
            int counter = 1;
            
            // Loop through all transactions
            for (Transaction transaction : transactions) {
                // Print each transaction with numbering
                System.out.println((counter++) + ". " + transaction);
            }
        } else {
            // Print message if no transactions exist
            System.out.println("\n📋 No transactions recorded yet.");
        }
    }
}
