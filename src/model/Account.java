package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Account class representing a bank account
 * Implements encapsulation with private fields and public getters/setters
 */
public class Account {
    private String accountNumber;
    private String accountHolderName;
    private String pin;
    private double balance;
    private boolean isActive;
    private int wrongPinAttempts;
    private LocalDateTime accountCreatedDate;
    private List<Transaction> transactions;
    
    // Constants
    private static final int MAX_WRONG_PIN_ATTEMPTS = 3;
    private static final double MIN_BALANCE_ALERT = 1000.0;
    
    /**
     * Constructor for creating a new account
     */
    public Account(String accountNumber, String accountHolderName, String pin, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.balance = initialBalance;
        this.isActive = true;
        this.wrongPinAttempts = 0;
        this.accountCreatedDate = LocalDateTime.now();
        this.transactions = new ArrayList<>();
    }
    
    /**
     * Constructor for loading account from file
     */
    public Account(String accountNumber, String accountHolderName, String pin, double balance, 
                   boolean isActive, int wrongPinAttempts, LocalDateTime accountCreatedDate) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.balance = balance;
        this.isActive = isActive;
        this.wrongPinAttempts = wrongPinAttempts;
        this.accountCreatedDate = accountCreatedDate;
        this.transactions = new ArrayList<>();
    }
    
    // Getters and Setters (Encapsulation)
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }
    
    public String getPin() {
        return pin;
    }
    
    public void setPin(String pin) {
        this.pin = pin;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public void setBalance(double balance) {
        this.balance = balance;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean active) {
        isActive = active;
    }
    
    public int getWrongPinAttempts() {
        return wrongPinAttempts;
    }
    
    public void setWrongPinAttempts(int wrongPinAttempts) {
        this.wrongPinAttempts = wrongPinAttempts;
    }
    
    public LocalDateTime getAccountCreatedDate() {
        return accountCreatedDate;
    }
    
    public List<Transaction> getTransactions() {
        return transactions;
    }
    
    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }
    
    /**
     * Verify PIN
     */
    public boolean verifyPin(String inputPin) {
        if (pin.equals(inputPin)) {
            wrongPinAttempts = 0; // Reset attempts on successful login
            return true;
        } else {
            wrongPinAttempts++;
            if (wrongPinAttempts >= MAX_WRONG_PIN_ATTEMPTS) {
                isActive = false; // Block account
            }
            return false;
        }
    }
    
    /**
     * Check if account is blocked
     */
    public boolean isBlocked() {
        return !isActive;
    }
    
    /**
     * Deposit money
     */
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    
    /**
     * Withdraw money
     */
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
    
    /**
     * Check if balance is low
     */
    public boolean isLowBalance() {
        return balance < MIN_BALANCE_ALERT;
    }
    
    /**
     * Calculate interest (simple interest)
     */
    public double calculateInterest(double rate, int months) {
        return (balance * rate * months) / (100 * 12);
    }
    
    /**
     * Add transaction to history
     */
    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }
    
    /**
     * Get mini statement (last 5 transactions)
     */
    public List<Transaction> getMiniStatement() {
        int size = transactions.size();
        int start = Math.max(0, size - 5);
        return new ArrayList<>(transactions.subList(start, size));
    }
    
    /**
     * Convert account to string for file storage
     */
    public String toFileString() {
        return accountNumber + "|" + accountHolderName + "|" + pin + "|" + 
               balance + "|" + isActive + "|" + wrongPinAttempts + "|" + 
               accountCreatedDate.toString();
    }
    
    @Override
    public String toString() {
        return "Account Number: " + accountNumber + "\n" +
               "Account Holder: " + accountHolderName + "\n" +
               "Balance: ₹" + String.format("%.2f", balance) + "\n" +
               "Status: " + (isActive ? "Active" : "Blocked") + "\n" +
               "Created Date: " + accountCreatedDate.toString();
    }
}

