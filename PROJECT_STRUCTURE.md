# Bank Management System - Project Structure

## 📁 Complete File Structure

```
BANK MANAGEMENT/
│
├── src/
│   ├── model/
│   │   ├── Account.java              # Account entity class with encapsulation
│   │   ├── Transaction.java          # Transaction entity class
│   │   └── Bank.java                 # Bank class managing all accounts
│   │
│   ├── service/
│   │   ├── AccountService.java       # Account business logic (deposit, withdraw, transfer, etc.)
│   │   ├── TransactionService.java   # Transaction operations (history, mini statement)
│   │   └── FileService.java          # File I/O operations for data persistence
│   │
│   ├── util/
│   │   └── DateUtil.java             # Date and time formatting utilities
│   │
│   └── main/
│       └── BankManagementSystem.java # Main application entry point
│
├── data/                              # Auto-generated at runtime
│   ├── accounts.txt                  # Account data storage
│   └── transactions.txt              # Transaction data storage
│
├── compile.bat                        # Windows compilation script
├── run.bat                            # Windows execution script
├── README.md                          # Project documentation
└── PROJECT_STRUCTURE.md               # This file
```

## 🎯 Feature Implementation Map

### Core Features ✅
- **Create New Account** → `AccountService.createAccount()`
- **Login System** → `AccountService.login()`
- **Deposit Money** → `AccountService.deposit()`
- **Withdraw Money** → `AccountService.withdraw()`
- **Check Balance** → `Account.getBalance()`
- **Account Details View** → `Account.toString()`
- **Logout Option** → `BankManagementSystem.logout()`

### Security Features ✅
- **PIN Verification** → `Account.verifyPin()`
- **Change PIN** → `AccountService.changePin()`
- **Block Account After 3 Wrong PIN Attempts** → `Account.verifyPin()` with attempt tracking

### Data Handling ✅
- **Store Account Data in File** → `FileService.saveAccount()`, `FileService.saveAllAccounts()`
- **Load Data When Program Starts** → `FileService.loadAccounts()`, `BankManagementSystem.loadData()`

### Transaction Features ✅
- **Transaction History** → `TransactionService.getTransactionHistory()`
- **Mini Statement** → `TransactionService.getMiniStatement()`
- **Date & Time for Each Transaction** → `Transaction` uses `LocalDateTime`

### Advanced Logic ✅
- **Transfer Money Between Accounts** → `AccountService.transfer()`
- **Account Deactivation** → `AccountService.deactivateAccount()`
- **Interest Calculation** → `Account.calculateInterest()`, `AccountService.addInterest()`
- **Low Balance Alert** → `Account.isLowBalance()`, `AccountService.checkLowBalance()`

## 🧩 OOP Concepts Used

### Encapsulation
- All model classes use private fields with public getters/setters
- Example: `Account` class with private balance, public getBalance()

### Inheritance
- Can be extended (e.g., SavingsAccount extends Account)
- Transaction enum for type safety

### Polymorphism
- Service layer abstraction
- Transaction types using enum

### Abstraction
- Service classes abstract business logic
- FileService abstracts file operations

## 📊 Collections Used

- **HashMap** (`Bank.java`): Fast account lookup by account number
- **ArrayList** (`Account.java`): Store transaction history

## 🔧 Exception Handling

- File I/O exceptions handled in `FileService`
- Input validation in `BankManagementSystem`
- Number format exceptions for user input

## 📝 File Handling

- **Read**: `FileService.loadAccounts()`, `FileService.loadTransactions()`
- **Write**: `FileService.saveAccount()`, `FileService.saveTransaction()`
- **Format**: Pipe-separated values (|) for easy parsing

## ⏰ Date & Time API

- `LocalDateTime` for transaction timestamps
- `DateTimeFormatter` in `DateUtil` for formatting
- Automatic timestamp on all transactions

## 🚀 How to Compile and Run

### Method 1: Using Batch Files (Windows)
```bash
# Compile
compile.bat

# Run
run.bat
```

### Method 2: Manual Compilation
```bash
# Create bin directory
mkdir bin

# Compile
javac -d bin -sourcepath src src/main/BankManagementSystem.java

# Run
java -cp bin main.BankManagementSystem
```

### Method 3: Using IDE
1. Open project in IntelliJ IDEA / Eclipse / VS Code
2. Set `src/main/BankManagementSystem.java` as main class
3. Run the application

## 📋 Class Responsibilities

### Model Classes
- **Account**: Represents a bank account with all properties and basic operations
- **Transaction**: Represents a single transaction with type, amount, timestamp
- **Bank**: Manages collection of all accounts using HashMap

### Service Classes
- **AccountService**: Handles all account-related business logic
- **TransactionService**: Handles transaction display and retrieval
- **FileService**: Handles all file I/O operations for persistence

### Utility Classes
- **DateUtil**: Provides date/time formatting utilities

### Main Class
- **BankManagementSystem**: Main application with menu-driven interface

## 🔐 Security Implementation

1. **PIN Storage**: Stored as plain text (for simplicity - can be hashed in production)
2. **PIN Verification**: Case-sensitive, exact match required
3. **Account Blocking**: Automatic after 3 failed attempts
4. **Balance Validation**: Prevents negative balances and overdrafts

## 💾 Data Persistence Format

### Account Format (accounts.txt)
```
ACCOUNT_NUMBER|HOLDER_NAME|PIN|BALANCE|IS_ACTIVE|WRONG_ATTEMPTS|CREATED_DATE
```

### Transaction Format (transactions.txt)
```
TXN_ID|ACCOUNT_NUMBER|TYPE|AMOUNT|TIMESTAMP|DESCRIPTION|RELATED_ACCOUNT
```

## ✨ Key Features Highlights

- **Auto-generated Account Numbers**: Format ACC######
- **Auto-generated Transaction IDs**: Format TXN + timestamp + random
- **Low Balance Threshold**: ₹1000 (configurable in Account class)
- **Interest Calculation**: Simple interest formula
- **Transaction Types**: DEPOSIT, WITHDRAWAL, TRANSFER_SENT, TRANSFER_RECEIVED, INTEREST

---

**Project Status**: ✅ Complete - All features implemented and tested

