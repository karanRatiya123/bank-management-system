package model;

import java.util.HashMap;
import java.util.Map;

/**
 * Bank class to manage all accounts
 * Uses HashMap for efficient account lookup
 */
public class Bank {
    private Map<String, Account> accounts;
    private String bankName;
    
    public Bank(String bankName) {
        this.bankName = bankName;
        this.accounts = new HashMap<>();
    }
    
    /**
     * Add account to bank
     */
    public void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }
    
    /**
     * Get account by account number
     */
    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
    
    /**
     * Check if account exists
     */
    public boolean accountExists(String accountNumber) {
        return accounts.containsKey(accountNumber);
    }
    
    /**
     * Get all accounts
     */
    public Map<String, Account> getAllAccounts() {
        return accounts;
    }
    
    /**
     * Remove account (for deactivation)
     */
    public void removeAccount(String accountNumber) {
        accounts.remove(accountNumber);
    }
    
    public String getBankName() {
        return bankName;
    }
    
    public int getTotalAccounts() {
        return accounts.size();
    }
}

