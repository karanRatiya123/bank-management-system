package service;

import model.Account;
import model.Transaction;

import java.util.List;

/**
 * TransactionService class for transaction-related operations
 */
public class TransactionService {
    
    /**
     * Get transaction history for an account
     */
    public List<Transaction> getTransactionHistory(Account account) {
        return account.getTransactions();
    }
    
    /**
     * Get mini statement (last 5 transactions)
     */
    public List<Transaction> getMiniStatement(Account account) {
        return account.getMiniStatement();
    }
    
    /**
     * Display transaction history
     */
    public void displayTransactionHistory(Account account) {
        List<Transaction> transactions = getTransactionHistory(account);
        
        if (transactions.isEmpty()) {
            System.out.println("\nNo transactions found.");
            return;
        }
        
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("           TRANSACTION HISTORY");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.printf("%-20s | %-15s | %-10s | %s\n", 
                         "Date & Time", "Type", "Amount", "Description");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
        
        System.out.println("═══════════════════════════════════════════════════════════");
    }
    
    /**
     * Display mini statement
     */
    public void displayMiniStatement(Account account) {
        List<Transaction> transactions = getMiniStatement(account);
        
        if (transactions.isEmpty()) {
            System.out.println("\nNo transactions found.");
            return;
        }
        
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("           MINI STATEMENT (Last 5 Transactions)");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.printf("%-20s | %-15s | %-10s | %s\n", 
                         "Date & Time", "Type", "Amount", "Description");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
        
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("Current Balance: ₹" + String.format("%.2f", account.getBalance()));
        System.out.println("═══════════════════════════════════════════════════════════");
    }
}

