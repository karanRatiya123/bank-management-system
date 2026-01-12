package service;

import model.Account;
import model.Transaction;
import model.Transaction.TransactionType;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * FileService class for handling file operations
 * Implements file handling for account and transaction data
 */
public class FileService {
    private static final String DATA_DIR = "data";
    private static final String ACCOUNTS_FILE = DATA_DIR + File.separator + "accounts.txt";
    private static final String TRANSACTIONS_FILE = DATA_DIR + File.separator + "transactions.txt";
    
    /**
     * Initialize data directory
     */
    public void initializeDataDirectory() {
        File dataDir = new File(DATA_DIR);
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }
    }
    
    /**
     * Save account to file
     */
    public void saveAccount(Account account) throws IOException {
        initializeDataDirectory();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ACCOUNTS_FILE, true))) {
            writer.write(account.toFileString());
            writer.newLine();
        }
    }
    
    /**
     * Load all accounts from file
     */
    public List<Account> loadAccounts() throws IOException {
        List<Account> accounts = new ArrayList<>();
        File file = new File(ACCOUNTS_FILE);
        
        if (!file.exists()) {
            return accounts;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(ACCOUNTS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null && !line.trim().isEmpty()) {
                String[] parts = line.split("\\|");
                if (parts.length >= 7) {
                    String accountNumber = parts[0];
                    String accountHolderName = parts[1];
                    String pin = parts[2];
                    double balance = Double.parseDouble(parts[3]);
                    boolean isActive = Boolean.parseBoolean(parts[4]);
                    int wrongPinAttempts = Integer.parseInt(parts[5]);
                    LocalDateTime createdDate = LocalDateTime.parse(parts[6]);
                    
                    Account account = new Account(accountNumber, accountHolderName, pin, balance, 
                                                isActive, wrongPinAttempts, createdDate);
                    accounts.add(account);
                }
            }
        }
        return accounts;
    }
    
    /**
     * Save all accounts to file (overwrite)
     */
    public void saveAllAccounts(List<Account> accounts) throws IOException {
        initializeDataDirectory();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ACCOUNTS_FILE, false))) {
            for (Account account : accounts) {
                writer.write(account.toFileString());
                writer.newLine();
            }
        }
    }
    
    /**
     * Save transaction to file
     */
    public void saveTransaction(Transaction transaction) throws IOException {
        initializeDataDirectory();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(TRANSACTIONS_FILE, true))) {
            writer.write(transaction.toFileString());
            writer.newLine();
        }
    }
    
    /**
     * Load all transactions from file
     */
    public List<Transaction> loadTransactions() throws IOException {
        List<Transaction> transactions = new ArrayList<>();
        File file = new File(TRANSACTIONS_FILE);
        
        if (!file.exists()) {
            return transactions;
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader(TRANSACTIONS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null && !line.trim().isEmpty()) {
                String[] parts = line.split("\\|");
                if (parts.length >= 7) {
                    String transactionId = parts[0];
                    String accountNumber = parts[1];
                    TransactionType type = TransactionType.valueOf(parts[2]);
                    double amount = Double.parseDouble(parts[3]);
                    LocalDateTime timestamp = LocalDateTime.parse(parts[4]);
                    String description = parts[5];
                    String relatedAccount = parts[6].equals("N/A") ? null : parts[6];
                    
                    Transaction transaction = new Transaction(transactionId, accountNumber, type, 
                                                            amount, timestamp, description, relatedAccount);
                    transactions.add(transaction);
                }
            }
        }
        return transactions;
    }
    
    /**
     * Clear all data (for testing purposes)
     */
    public void clearAllData() {
        new File(ACCOUNTS_FILE).delete();
        new File(TRANSACTIONS_FILE).delete();
    }
}

