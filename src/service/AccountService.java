package service;

import model.Account;
import model.Bank;
import model.Transaction;
import model.Transaction.TransactionType;

import java.io.IOException;
import java.util.List;
import java.util.Random;

/**
 * AccountService class for account-related operations
 */
public class AccountService {
    private Bank bank;
    private FileService fileService;
    private Random random;
    
    public AccountService(Bank bank, FileService fileService) {
        this.bank = bank;
        this.fileService = fileService;
        this.random = new Random();
    }
    
    /**
     * Create a new account
     */
    public Account createAccount(String accountHolderName, String pin, double initialBalance) throws IOException {
        String accountNumber = generateAccountNumber();
        
        Account account = new Account(accountNumber, accountHolderName, pin, initialBalance);
        bank.addAccount(account);
        fileService.saveAccount(account);
        
        // Create initial deposit transaction
        if (initialBalance > 0) {
            Transaction transaction = new Transaction(
                generateTransactionId(),
                accountNumber,
                TransactionType.DEPOSIT,
                initialBalance,
                "Initial Deposit"
            );
            account.addTransaction(transaction);
            fileService.saveTransaction(transaction);
        }
        
        return account;
    }
    
    /**
     * Login to account
     */
    public Account login(String accountNumber, String pin) {
        Account account = bank.getAccount(accountNumber);
        
        if (account == null) {
            return null;
        }
        
        if (account.isBlocked()) {
            return null; // Account is blocked
        }
        
        if (account.verifyPin(pin)) {
            return account;
        }
        
        return null;
    }
    
    /**
     * Change PIN
     */
    public boolean changePin(Account account, String oldPin, String newPin) throws IOException {
        if (account.verifyPin(oldPin)) {
            account.setPin(newPin);
            saveAccountData();
            return true;
        }
        return false;
    }
    
    /**
     * Deposit money
     */
    public boolean deposit(Account account, double amount) throws IOException {
        if (amount <= 0) {
            return false;
        }
        
        account.deposit(amount);
        
        Transaction transaction = new Transaction(
            generateTransactionId(),
            account.getAccountNumber(),
            TransactionType.DEPOSIT,
            amount,
            "Cash Deposit"
        );
        account.addTransaction(transaction);
        fileService.saveTransaction(transaction);
        
        saveAccountData();
        return true;
    }
    
    /**
     * Withdraw money
     */
    public boolean withdraw(Account account, double amount) throws IOException {
        if (amount <= 0 || amount > account.getBalance()) {
            return false;
        }
        
        boolean success = account.withdraw(amount);
        
        if (success) {
            Transaction transaction = new Transaction(
                generateTransactionId(),
                account.getAccountNumber(),
                TransactionType.WITHDRAWAL,
                amount,
                "Cash Withdrawal"
            );
            account.addTransaction(transaction);
            fileService.saveTransaction(transaction);
            
            saveAccountData();
        }
        
        return success;
    }
    
    /**
     * Transfer money between accounts
     */
    public boolean transfer(Account fromAccount, String toAccountNumber, double amount) throws IOException {
        Account toAccount = bank.getAccount(toAccountNumber);
        
        if (toAccount == null || toAccount.isBlocked()) {
            return false;
        }
        
        if (amount <= 0 || amount > fromAccount.getBalance()) {
            return false;
        }
        
        // Withdraw from sender
        fromAccount.withdraw(amount);
        Transaction sentTransaction = new Transaction(
            generateTransactionId(),
            fromAccount.getAccountNumber(),
            TransactionType.TRANSFER_SENT,
            amount,
            "Transfer to " + toAccountNumber,
            toAccountNumber
        );
        fromAccount.addTransaction(sentTransaction);
        fileService.saveTransaction(sentTransaction);
        
        // Deposit to receiver
        toAccount.deposit(amount);
        Transaction receivedTransaction = new Transaction(
            generateTransactionId(),
            toAccountNumber,
            TransactionType.TRANSFER_RECEIVED,
            amount,
            "Transfer from " + fromAccount.getAccountNumber(),
            fromAccount.getAccountNumber()
        );
        toAccount.addTransaction(receivedTransaction);
        fileService.saveTransaction(receivedTransaction);
        
        saveAccountData();
        return true;
    }
    
    /**
     * Deactivate account
     */
    public boolean deactivateAccount(Account account) throws IOException {
        account.setActive(false);
        saveAccountData();
        return true;
    }
    
    /**
     * Calculate and add interest
     */
    public boolean addInterest(Account account, double rate, int months) throws IOException {
        double interest = account.calculateInterest(rate, months);
        
        if (interest > 0) {
            account.deposit(interest);
            
            Transaction transaction = new Transaction(
                generateTransactionId(),
                account.getAccountNumber(),
                TransactionType.INTEREST,
                interest,
                String.format("Interest @ %.2f%% for %d months", rate, months)
            );
            account.addTransaction(transaction);
            fileService.saveTransaction(transaction);
            
            saveAccountData();
            return true;
        }
        
        return false;
    }
    
    /**
     * Check low balance alert
     */
    public boolean checkLowBalance(Account account) {
        return account.isLowBalance();
    }
    
    /**
     * Generate unique account number
     */
    private String generateAccountNumber() {
        String accountNumber;
        do {
            accountNumber = "ACC" + String.format("%06d", random.nextInt(1000000));
        } while (bank.accountExists(accountNumber));
        
        return accountNumber;
    }
    
    /**
     * Generate unique transaction ID
     */
    private String generateTransactionId() {
        return "TXN" + System.currentTimeMillis() + random.nextInt(1000);
    }
    
    /**
     * Save account data to file
     */
    private void saveAccountData() throws IOException {
        List<Account> accounts = bank.getAllAccounts().values().stream()
            .collect(java.util.stream.Collectors.toList());
        fileService.saveAllAccounts(accounts);
    }
}

