# 🛍️ Mini POS System - Complete Implementation

A comprehensive Point of Sale (POS) system demonstrating Object-Oriented Programming principles in Java with multiple payment methods and notification channels.

## 📋 Project Overview

This project implements a fully-functional POS system that showcases core OOP concepts through practical application:

- **Abstract Classes**: `Payment` base class with multiple implementations
- **Interfaces**: `Notification` interface with multiple implementations  
- **Polymorphism**: Payment types and notification services work through common interfaces
- **Encapsulation**: Private data with controlled access through getters/setters
- **Inheritance**: Payment subclasses inherit from Payment abstract class
- **Separation of Concerns**: Model, Service, and Main packages with clear responsibilities

## 📁 Project Structure

```
pos_system/
├── src/
│   ├── main/
│   │   └── Main.java                 # Application entry point
│   ├── model/
│   │   ├── Payment.java              # Abstract payment class
│   │   ├── PaymentException.java     # Custom exception
│   │   ├── CashPayment.java          # Cash payment implementation
│   │   ├── EWalletPayment.java       # E-Wallet implementation
│   │   ├── BankTransferPayment.java  # Bank transfer implementation
│   │   ├── Transaction.java          # Transaction record
│   │   ├── TransactionHistory.java   # History manager
│   │   └── POSSystem.java            # System orchestrator
│   └── service/
│       ├── Notification.java         # Notification interface
│       ├── EmailNotification.java    # Email implementation
│       ├── SMSNotification.java      # SMS implementation
│       └── PushNotification.java     # Push notification implementation
├── bin/                              # Compiled classes
├── DOCUMENTATION.txt                 # Comprehensive documentation
└── README.md                         # This file
```

## ✨ Features Implemented

### ✅ Mandatory Features
- ✓ **3+ Payment Methods**: Cash, E-Wallet (PayPal/Apple Pay/Google Pay), Bank Transfer
- ✓ **3+ Notification Types**: Email, SMS, Push Notification
- ✓ **Polymorphism**: Payment processing and notifications use polymorphic behavior
- ✓ **Separation of Concerns**: Clear model, service, and main packages

### ⭐ Advanced Features (Bonus)
- ✓ **Transaction IDs**: Unique identifiers for each transaction (TXN-timestamp-random)
- ✓ **Payment Status**: SUCCESS/FAILED/PENDING tracking
- ✓ **Exception Handling**: Custom PaymentException with comprehensive error handling
- ✓ **Transaction History**: ArrayList storing all transactions with statistics
- ✓ **Input Validation**: Email, phone number, and device token validation
- ✓ **Security Features**: Account number and phone masking
- ✓ **Multiple Notifications**: Send via multiple channels simultaneously
- ✓ **Comprehensive Reporting**: Transaction history with statistics and audit trail

## 🚀 Quick Start

### Compile
```bash
cd /home/km/Modelos/JAVA/pos_system
javac -d bin src/model/*.java src/service/*.java src/main/*.java
```

### Run
```bash
java -cp bin main.Main
```

### Expected Output
The program will demonstrate:
- 6 different transactions with various payment methods
- Notification sending through all 3 channels
- Success and failure scenarios
- Input validation errors
- Comprehensive transaction report with statistics

## 📊 Class Descriptions

### Model Package

**Payment (Abstract)**
- Base class for all payment methods
- Abstract methods: `processPayment()`, `getPaymentMethod()`
- Properties: `transactionId`, `amount`, `paymentStatus`

**CashPayment**
- Handles cash transactions
- Validates sufficient cash amount
- Calculates change

**EWalletPayment**
- Handles e-wallet payments (PayPal, Apple Pay, Google Pay)
- Validates wallet provider and account
- Simulates network communication with random failures

**BankTransferPayment**
- Handles bank transfers
- Validates bank information
- Masks account number for security
- Longer processing time simulation

### Service Package

**Notification (Interface)**
- Contract for notification services
- Methods: `sendNotification()`, `getNotificationType()`, `isValidRecipient()`

**EmailNotification**
- Validates email format (@, . symbols)
- Sends formatted email notifications

**SMSNotification**
- Validates phone number (10-15 digits)
- Masks phone number for display
- Sends formatted SMS notifications

**PushNotification**
- Validates device token format (20+ chars, alphanumeric)
- Masks device token for display
- Sends formatted push notifications

### Support Classes

**Transaction**
- Records individual transaction details
- Stores customer, product, payment, and timestamp

**TransactionHistory**
- Manages ArrayList of transactions
- Provides statistics and reporting
- Methods for filtering by status and ID

**POSSystem**
- Main orchestrator
- Manages payment processing and notifications
- Coordinates transaction recording and reporting

## 🎓 Learning Outcomes

Students will learn:

1. **Abstract Classes** - Design and implementation
2. **Interfaces** - Contract-based design
3. **Polymorphism** - Runtime method binding
4. **Encapsulation** - Data protection and access control
5. **Inheritance** - Code reuse and specialization
6. **Exception Handling** - Custom exceptions and recovery
7. **Collections** - ArrayList usage and iteration
8. **OOP Design Patterns** - Strategy, Observer, and Manager patterns

## 💬 Code Comments

**Every line of code includes detailed comments explaining:**
- What the line does
- Why it's needed
- How it demonstrates OOP concepts
- Validation and error handling logic
- Data formatting and security practices

This makes the code highly educational and suitable for learning Java OOP.

## 🔄 Transaction Flow

1. Create Payment object (specific type: Cash, EWallet, or BankTransfer)
2. Call `POSSystem.processPayment()` with payment, customer, product, and recipient details
3. System validates and processes payment using polymorphic `processPayment()` call
4. On success:
   - Records transaction in history
   - Sends success notification through all registered channels
5. On failure:
   - Records failed transaction for audit trail
   - Sends failure notification with error details
   - User can retry

## 📈 Example Scenarios

### Successful Cash Payment
```
Customer: John Smith
Payment: Cash $50 (received $100, change $50)
Notifications: Email, SMS, Push - all successful
Result: SUCCESS ✓
```

### Failed E-Wallet Payment
```
Customer: Jane Doe
Payment: PayPal $75.50 (random failure simulation)
Error: E-wallet payment declined by provider
Notifications: Email (invalid), SMS sent with error, Push (invalid)
Result: FAILED ✗
```

### Successful Bank Transfer
```
Customer: Michael Johnson
Payment: Chase Bank Transfer $125
Notifications: Email (invalid), SMS (invalid), Push successful
Result: SUCCESS ✓
```

## 🛡️ Security Features

- **Account Masking**: Shows only last 4 digits (e.g., **** **** **** 1234)
- **Phone Masking**: Shows only last 4 digits (e.g., +XXX-XXX-XX1234)
- **Device Token Masking**: Shows first 8 and last 8 characters
- **Input Validation**: Format validation for all recipient types

## 📝 Sample Output

```
╔════════════════════════════════════════╗
║   🛍️  MINI POS SYSTEM DEMONSTRATION   ║
║  Multiple Payments & Notifications     ║
╚════════════════════════════════════════╝

══════════════════════════════════════════════════
Processing Payment for: John Smith
Payment Method: Cash Payment
Amount: $50.0
══════════════════════════════════════════════════

[Email, SMS, and Push notifications displayed]

✅ Payment processed successfully!

[Additional transactions...]

╔════════════════════════════════════════════════════════╗
║           TRANSACTION HISTORY REPORT                    ║
╠════════════════════════════════════════════════════════╣
║ Total Transactions: 6                                 ║
║ Successful: 5                                         ║
║ Failed: 1                                            ║
╠════════════════════════════════════════════════════════╣
║ Total Revenue: $349.99                                ║
║ Failed Attempts: $75.50                               ║
╚════════════════════════════════════════════════════════╝
```

## 🎯 Key Takeaways

This project demonstrates:

✓ How abstract classes provide common structure  
✓ How interfaces define contracts for implementations  
✓ How polymorphism enables flexible, extensible code  
✓ How encapsulation protects data integrity  
✓ How separation of concerns improves maintainability  
✓ How exception handling ensures robustness  
✓ How collections manage dynamic data  
✓ Real-world POS system design patterns  

## 📚 Documentation

For comprehensive documentation including detailed class descriptions, OOP concept explanations, and execution flow diagrams, see `DOCUMENTATION.txt`.

## ✅ Validation Checklist

- [x] Abstract class with multiple implementations (Payment)
- [x] Interface with multiple implementations (Notification)
- [x] 3+ payment methods (Cash, E-Wallet, Bank Transfer)
- [x] 3+ notification types (Email, SMS, Push)
- [x] Polymorphism demonstrated
- [x] Separation of concerns
- [x] Transaction IDs generated
- [x] Payment status tracking
- [x] Exception handling with custom exceptions
- [x] Transaction history in ArrayList
- [x] Input validation
- [x] Comments on every line
- [x] Real-world POS system features
- [x] Comprehensive reporting

---

**Created**: April 2026  
**Language**: Java  
**OOP Concepts**: Abstract Classes, Interfaces, Polymorphism, Encapsulation, Inheritance, Exception Handling  
**Data Structures**: ArrayList, Collections  
**Design Patterns**: Strategy, Observer, Manager
