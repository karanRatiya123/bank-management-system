package main;

import model.Account;
import model.Bank;
import service.AccountService;
import service.FileService;
import service.TransactionService;

import java.io.IOException;
import java.util.Scanner;

/**
 * Main Bank Management System class
 * Implements all features with menu-driven interface
 */
public class BankManagementSystem {
    private Bank bank;
    private AccountService accountService;
    private TransactionService transactionService;
    private FileService fileService;
    private Scanner scanner;
    private Account currentAccount;
    
    public BankManagementSystem() {
        bank = new Bank("Secure Bank");
        fileService = new FileService();
        accountService = new AccountService(bank, fileService);
        transactionService = new TransactionService();
        scanner = new Scanner(System.in);
        currentAccount = null;
    }
    
    /**
     * Main method
     */
    public static void main(String[] args) {
        BankManagementSystem system = new BankManagementSystem();
        system.start();
    }
    
    /**
     * Start the application
     */
    public void start() {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("        WELCOME TO " + bank.getBankName().toUpperCase());
        System.out.println("═══════════════════════════════════════════════════════════");
        
        // Load data from files
        loadData();
        
        // Main menu loop
        while (true) {
            if (currentAccount == null) {
                showMainMenu();
            } else {
                showUserMenu();
            }
        }
    }
    
    /**
     * Load data from files when program starts
     */
    private void loadData() {
        try {
            // Load accounts
            var accounts = fileService.loadAccounts();
            for (Account account : accounts) {
                bank.addAccount(account);
            }
            
            // Load transactions
            var transactions = fileService.loadTransactions();
            for (var transaction : transactions) {
                Account account = bank.getAccount(transaction.getAccountNumber());
                if (account != null) {
                    account.addTransaction(transaction);
                }
            }
            
            System.out.println("\n✓ Data loaded successfully!");
            System.out.println("Total Accounts: " + bank.getTotalAccounts());
        } catch (IOException e) {
            System.out.println("\n⚠ No existing data found. Starting fresh...");
        }
    }
    
    /**
     * Show main menu (when not logged in)
     */
    private void showMainMenu() {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("                      MAIN MENU");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("1. Create New Account");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.print("Enter your choice: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                createAccount();
                break;
            case 2:
                login();
                break;
            case 3:
                System.out.println("\nThank you for using " + bank.getBankName() + "!");
                System.exit(0);
                break;
            default:
                System.out.println("\n❌ Invalid choice! Please try again.");
        }
    }
    
    /**
     * Show user menu (when logged in)
     */
    private void showUserMenu() {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("                  WELCOME, " + currentAccount.getAccountHolderName().toUpperCase());
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("1. Deposit Money");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Check Balance");
        System.out.println("4. Account Details");
        System.out.println("5. Transaction History");
        System.out.println("6. Mini Statement");
        System.out.println("7. Transfer Money");
        System.out.println("8. Change PIN");
        System.out.println("9. Deactivate Account");
        System.out.println("10. Calculate Interest");
        System.out.println("11. Logout");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.print("Enter your choice: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                depositMoney();
                break;
            case 2:
                withdrawMoney();
                break;
            case 3:
                checkBalance();
                break;
            case 4:
                viewAccountDetails();
                break;
            case 5:
                viewTransactionHistory();
                break;
            case 6:
                viewMiniStatement();
                break;
            case 7:
                transferMoney();
                break;
            case 8:
                changePin();
                break;
            case 9:
                deactivateAccount();
                break;
            case 10:
                calculateInterest();
                break;
            case 11:
                logout();
                break;
            default:
                System.out.println("\n❌ Invalid choice! Please try again.");
        }
    }
    
    /**
     * Create new account
     */
    private void createAccount() {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("              CREATE NEW ACCOUNT");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine().trim();
        
        if (name.isEmpty()) {
            System.out.println("\n❌ Name cannot be empty!");
            return;
        }
        
        System.out.print("Enter PIN (4 digits): ");
        String pin = scanner.nextLine().trim();
        
        if (pin.length() != 4 || !pin.matches("\\d+")) {
            System.out.println("\n❌ PIN must be 4 digits!");
            return;
        }
        
        System.out.print("Enter Initial Deposit Amount: ₹");
        double initialBalance = getDoubleInput();
        
        if (initialBalance < 0) {
            System.out.println("\n❌ Initial deposit cannot be negative!");
            return;
        }
        
        try {
            Account account = accountService.createAccount(name, pin, initialBalance);
            System.out.println("\n✅ Account created successfully!");
            System.out.println("Account Number: " + account.getAccountNumber());
            System.out.println("Please note your account number for future login.");
        } catch (IOException e) {
            System.out.println("\n❌ Error creating account: " + e.getMessage());
        }
    }
    
    /**
     * Login system
     */
    private void login() {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("                      LOGIN");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine().trim();
        
        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine().trim();
        
        Account account = accountService.login(accountNumber, pin);
        
        if (account == null) {
            Account tempAccount = bank.getAccount(accountNumber);
            if (tempAccount != null && tempAccount.isBlocked()) {
                System.out.println("\n❌ Account is blocked due to 3 wrong PIN attempts!");
                System.out.println("Please contact bank administrator.");
            } else {
                System.out.println("\n❌ Invalid account number or PIN!");
            }
        } else {
            currentAccount = account;
            System.out.println("\n✅ Login successful!");
            
            // Check for low balance alert
            if (accountService.checkLowBalance(currentAccount)) {
                System.out.println("\n⚠️  LOW BALANCE ALERT!");
                System.out.println("Your balance is below ₹1000. Please maintain sufficient balance.");
            }
        }
    }
    
    /**
     * Deposit money
     */
    private void depositMoney() {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("                  DEPOSIT MONEY");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        System.out.print("Enter amount to deposit: ₹");
        double amount = getDoubleInput();
        
        if (amount <= 0) {
            System.out.println("\n❌ Invalid amount!");
            return;
        }
        
        try {
            if (accountService.deposit(currentAccount, amount)) {
                System.out.println("\n✅ Amount deposited successfully!");
                System.out.println("New Balance: ₹" + String.format("%.2f", currentAccount.getBalance()));
            } else {
                System.out.println("\n❌ Deposit failed!");
            }
        } catch (IOException e) {
            System.out.println("\n❌ Error: " + e.getMessage());
        }
    }
    
    /**
     * Withdraw money
     */
    private void withdrawMoney() {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("                 WITHDRAW MONEY");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        System.out.print("Enter amount to withdraw: ₹");
        double amount = getDoubleInput();
        
        if (amount <= 0) {
            System.out.println("\n❌ Invalid amount!");
            return;
        }
        
        try {
            if (accountService.withdraw(currentAccount, amount)) {
                System.out.println("\n✅ Amount withdrawn successfully!");
                System.out.println("Remaining Balance: ₹" + String.format("%.2f", currentAccount.getBalance()));
                
                // Check low balance after withdrawal
                if (accountService.checkLowBalance(currentAccount)) {
                    System.out.println("\n⚠️  LOW BALANCE ALERT!");
                }
            } else {
                System.out.println("\n❌ Withdrawal failed! Insufficient balance.");
            }
        } catch (IOException e) {
            System.out.println("\n❌ Error: " + e.getMessage());
        }
    }
    
    /**
     * Check balance
     */
    private void checkBalance() {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("                  ACCOUNT BALANCE");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("Account Number: " + currentAccount.getAccountNumber());
        System.out.println("Account Holder: " + currentAccount.getAccountHolderName());
        System.out.println("Balance: ₹" + String.format("%.2f", currentAccount.getBalance()));
        System.out.println("═══════════════════════════════════════════════════════════");
    }
    
    /**
     * View account details
     */
    private void viewAccountDetails() {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("                 ACCOUNT DETAILS");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println(currentAccount);
        System.out.println("═══════════════════════════════════════════════════════════");
    }
    
    /**
     * View transaction history
     */
    private void viewTransactionHistory() {
        transactionService.displayTransactionHistory(currentAccount);
    }
    
    /**
     * View mini statement
     */
    private void viewMiniStatement() {
        transactionService.displayMiniStatement(currentAccount);
    }
    
    /**
     * Transfer money between accounts
     */
    private void transferMoney() {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("                 TRANSFER MONEY");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        System.out.print("Enter recipient account number: ");
        String toAccountNumber = scanner.nextLine().trim();
        
        if (!bank.accountExists(toAccountNumber)) {
            System.out.println("\n❌ Recipient account does not exist!");
            return;
        }
        
        if (toAccountNumber.equals(currentAccount.getAccountNumber())) {
            System.out.println("\n❌ Cannot transfer to your own account!");
            return;
        }
        
        System.out.print("Enter amount to transfer: ₹");
        double amount = getDoubleInput();
        
        if (amount <= 0) {
            System.out.println("\n❌ Invalid amount!");
            return;
        }
        
        try {
            if (accountService.transfer(currentAccount, toAccountNumber, amount)) {
                System.out.println("\n✅ Transfer successful!");
                System.out.println("Amount transferred: ₹" + String.format("%.2f", amount));
                System.out.println("To Account: " + toAccountNumber);
                System.out.println("Remaining Balance: ₹" + String.format("%.2f", currentAccount.getBalance()));
            } else {
                System.out.println("\n❌ Transfer failed! Insufficient balance or invalid account.");
            }
        } catch (IOException e) {
            System.out.println("\n❌ Error: " + e.getMessage());
        }
    }
    
    /**
     * Change PIN
     */
    private void changePin() {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("                    CHANGE PIN");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        System.out.print("Enter current PIN: ");
        String oldPin = scanner.nextLine().trim();
        
        System.out.print("Enter new PIN (4 digits): ");
        String newPin = scanner.nextLine().trim();
        
        if (newPin.length() != 4 || !newPin.matches("\\d+")) {
            System.out.println("\n❌ New PIN must be 4 digits!");
            return;
        }
        
        try {
            if (accountService.changePin(currentAccount, oldPin, newPin)) {
                System.out.println("\n✅ PIN changed successfully!");
            } else {
                System.out.println("\n❌ PIN change failed! Incorrect current PIN.");
            }
        } catch (IOException e) {
            System.out.println("\n❌ Error: " + e.getMessage());
        }
    }
    
    /**
     * Deactivate account
     */
    private void deactivateAccount() {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("                DEACTIVATE ACCOUNT");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        System.out.print("Are you sure you want to deactivate your account? (yes/no): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();
        
        if (confirmation.equals("yes")) {
            try {
                accountService.deactivateAccount(currentAccount);
                System.out.println("\n✅ Account deactivated successfully!");
                System.out.println("You will be logged out.");
                logout();
            } catch (IOException e) {
                System.out.println("\n❌ Error: " + e.getMessage());
            }
        } else {
            System.out.println("\nAccount deactivation cancelled.");
        }
    }
    
    /**
     * Calculate interest
     */
    private void calculateInterest() {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("                CALCULATE INTEREST");
        System.out.println("═══════════════════════════════════════════════════════════");
        
        System.out.print("Enter interest rate (per annum %): ");
        double rate = getDoubleInput();
        
        if (rate <= 0 || rate > 100) {
            System.out.println("\n❌ Invalid interest rate!");
            return;
        }
        
        System.out.print("Enter number of months: ");
        int months = getIntInput();
        
        if (months <= 0) {
            System.out.println("\n❌ Invalid number of months!");
            return;
        }
        
        double interest = currentAccount.calculateInterest(rate, months);
        System.out.println("\nInterest Calculation:");
        System.out.println("Principal: ₹" + String.format("%.2f", currentAccount.getBalance()));
        System.out.println("Rate: " + rate + "% per annum");
        System.out.println("Time: " + months + " months");
        System.out.println("Interest: ₹" + String.format("%.2f", interest));
        
        System.out.print("\nDo you want to add this interest to your account? (yes/no): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();
        
        if (confirmation.equals("yes")) {
            try {
                if (accountService.addInterest(currentAccount, rate, months)) {
                    System.out.println("\n✅ Interest added successfully!");
                    System.out.println("New Balance: ₹" + String.format("%.2f", currentAccount.getBalance()));
                }
            } catch (IOException e) {
                System.out.println("\n❌ Error: " + e.getMessage());
            }
        }
    }
    
    /**
     * Logout
     */
    private void logout() {
        System.out.println("\n✅ Logged out successfully!");
        currentAccount = null;
    }
    
    /**
     * Get integer input from user
     */
    private int getIntInput() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Please enter a number: ");
            }
        }
    }
    
    /**
     * Get double input from user
     */
    private double getDoubleInput() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Please enter a number: ");
            }
        }
    }
}

