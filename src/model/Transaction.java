package model;

import java.time.LocalDateTime;

/**
 * Transaction class representing a bank transaction
 */
public class Transaction {
    private String transactionId;
    private String accountNumber;
    private TransactionType type;
    private double amount;
    private LocalDateTime timestamp;
    private String description;
    private String relatedAccount; // For transfer transactions
    
    public enum TransactionType {
        DEPOSIT, WITHDRAWAL, TRANSFER_SENT, TRANSFER_RECEIVED, INTEREST
    }
    
    /**
     * Constructor for regular transactions
     */
    public Transaction(String transactionId, String accountNumber, TransactionType type, 
                      double amount, String description) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.description = description;
        this.relatedAccount = null;
    }
    
    /**
     * Constructor for transfer transactions
     */
    public Transaction(String transactionId, String accountNumber, TransactionType type, 
                      double amount, String description, String relatedAccount) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.description = description;
        this.relatedAccount = relatedAccount;
    }
    
    /**
     * Constructor for loading from file
     */
    public Transaction(String transactionId, String accountNumber, TransactionType type, 
                      double amount, LocalDateTime timestamp, String description, String relatedAccount) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.timestamp = timestamp;
        this.description = description;
        this.relatedAccount = relatedAccount;
    }
    
    // Getters and Setters
    public String getTransactionId() {
        return transactionId;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public TransactionType getType() {
        return type;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getRelatedAccount() {
        return relatedAccount;
    }
    
    /**
     * Convert transaction to string for file storage
     */
    public String toFileString() {
        return transactionId + "|" + accountNumber + "|" + type.name() + "|" + 
               amount + "|" + timestamp.toString() + "|" + description + "|" + 
               (relatedAccount != null ? relatedAccount : "N/A");
    }
    
    @Override
    public String toString() {
        String typeStr = type.name().replace("_", " ");
        String related = relatedAccount != null ? " | To/From: " + relatedAccount : "";
        return String.format("%-20s | %-15s | ₹%-10.2f | %s%s", 
                           timestamp.toString(), typeStr, amount, description, related);
    }
}

