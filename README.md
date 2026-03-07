# Bank Management System

A comprehensive Bank Management System built in Java with Object-Oriented Programming principles, featuring secure account management, transaction handling, and file-based data persistence.

## 🎯 Features

### 🧱 Core Features
- ✅ **Create New Account** - Register new bank accounts with account holder details
- ✅ **Login System** - Secure login with account number and PIN
- ✅ **Deposit Money** - Add funds to account with transaction recording
- ✅ **Withdraw Money** - Withdraw funds with balance validation
- ✅ **Check Balance** - View current account balance
- ✅ **Account Details View** - Display complete account information
- ✅ **Logout Option** - Secure logout functionality

### 🔐 Security Features
- ✅ **PIN Verification** - Secure PIN-based authentication
- ✅ **Change PIN** - Update account PIN with verification
- ✅ **Block Account After 3 Wrong PIN Attempts** - Automatic account blocking for security

### 📁 Data Handling
- ✅ **Store Account Data in File** - Persistent storage using file handling
- ✅ **Load Data When Program Starts** - Automatic data loading on application startup

### 🧾 Transaction Features
- ✅ **Transaction History** - Complete list of all transactions
- ✅ **Mini Statement** - Last 5 transactions summary
- ✅ **Date & Time for Each Transaction** - Timestamped transaction records

### 🧠 Advanced Logic
- ✅ **Transfer Money Between Accounts** - Inter-account money transfer
- ✅ **Account Deactivation** - Account closure functionality
- ✅ **Interest Calculation** - Simple interest calculation and addition
- ✅ **Low Balance Alert** - Automatic notification when balance is low

---

## 🏗️ Project Structure

```
BankManagement/
├── src/
│   ├── model/
│   │   ├── Account.java          # Account entity with encapsulation
│   │   ├── Transaction.java      # Transaction entity
│   │   └── Bank.java             # Bank class managing all accounts
│   ├── service/
│   │   ├── AccountService.java   # Account-related business logic
│   │   ├── TransactionService.java # Transaction-related operations
│   │   └── FileService.java      # File handling operations
│   ├── util/
│   │   └── DateUtil.java         # Date and time utility
│   └── main/
│       └── BankManagementSystem.java # Main application class
├── data/
│   ├── accounts.txt              # Account data storage (auto-generated)
│   └── transactions.txt          # Transaction data storage (auto-generated)
└── README.md
```

---

## 🧩 Technical Concepts Used

### Object-Oriented Programming (OOP)
- **Classes & Objects**: Account, Transaction, Bank classes
- **Inheritance**: Can be extended for different account types
- **Encapsulation**: Private fields with public getters/setters
- **Abstraction**: Service layer abstraction

### Collections
- **ArrayList**: For storing transactions
- **HashMap**: For efficient account lookup by account number

### Exception Handling
- Try-catch blocks for file operations
- Input validation and error handling

### File Handling
- Reading from and writing to text files
- Data persistence across application sessions

### Control Structures
- **Loops**: While loops for menu navigation
- **Switch**: Menu-driven interface
- **Conditions**: If-else for validation and logic

### Java Date & Time API
- `LocalDateTime` for transaction timestamps
- `DateTimeFormatter` for date formatting

---

## 🚀 How to Run

### Prerequisites
- Java JDK 8 or higher
- Any Java IDE (IntelliJ IDEA, Eclipse, VS Code) or command line

### Compilation and Execution

#### Using Command Line:
```bash
# Navigate to project directory
cd "BankManagement"

# Compile all Java files
javac -d bin -sourcepath src src/main/BankManagementSystem.java

# Run the application
java -cp bin main.BankManagementSystem
```

#### Using IDE:
1. Open the project in your IDE
2. Set `src/main/BankManagementSystem.java` as the main class
3. Run the application

---

## 📖 Usage Guide

### Creating an Account
1. Select option `1` from main menu
2. Enter account holder name
3. Enter 4-digit PIN
4. Enter initial deposit amount
5. Note your account number for future login

### Logging In
1. Select option `2` from main menu
2. Enter your account number
3. Enter your PIN
4. If PIN is incorrect 3 times, account will be blocked

### Available Operations (After Login)
| Option | Operation |
|--------|-----------|
| 1 | Deposit Money |
| 2 | Withdraw Money |
| 3 | Check Balance |
| 4 | Account Details |
| 5 | Transaction History |
| 6 | Mini Statement (Last 5) |
| 7 | Transfer Money |
| 8 | Change PIN |
| 9 | Calculate & Apply Interest |
| 10 | Deactivate Account |
| 11 | Logout |

---

## 🔒 Security Features

1. **PIN Protection**: 4-digit PIN required for all account access
2. **Account Blocking**: Automatic blocking after 3 failed login attempts
3. **Balance Validation**: Prevents overdraft and invalid transactions
4. **Transaction Logging**: All transactions are recorded with timestamps

---

## 💾 Data Storage

- Account data is stored in `data/accounts.txt`
- Transaction data is stored in `data/transactions.txt`
- Data is automatically loaded when the application starts
- All changes are persisted immediately

---

## 🎨 Design Patterns

- **Service Layer Pattern**: Separation of business logic from data access
- **Repository Pattern**: FileService acts as data repository
- **Singleton-like Pattern**: Single Bank instance managing all accounts

---

## 📝 Notes

- Account numbers are auto-generated in format: `ACC######`
- Transaction IDs are auto-generated with timestamp
- Low balance threshold is set to ₹1000
- Interest calculation uses simple interest formula: `SI = P × R × T / 100`
- All monetary values are in Indian Rupees (₹)

---

## 🔮 Future Enhancements

- Database integration (MySQL/PostgreSQL)
- GUI implementation (Java Swing/JavaFX)
- Multiple account types (Savings, Current, Fixed Deposit)
- Email/SMS notifications
- Online banking features
- Admin panel
- Report generation (PDF)

---

## 👨‍💻 Author

Bank Management System — Java OOP Project

## 📄 License

This project is for educational purposes.

---

**Happy Banking! 🏦**
