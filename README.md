# Datheon Java Internship

A collection of Java programming projects developed as part of the Datheon Java Internship. These projects demonstrate core Java concepts, object-oriented programming, data structures, and exception handling.

## Technologies Used

- Java
- JDK 17+
- Visual Studio Code
- Git and GitHub

---

# Task 1 – Student Grade Management System

## Project Overview

A console-based Java application designed to manage student information and academic grades.

## Features

- Add student records.
- Store student details.
- Manage student grades.
- Calculate student averages.
- Search and access student records.
- Organize student data using ArrayList.

## Concepts Used

- Classes and Objects
- Constructors
- Encapsulation
- Getters and Setters
- ArrayList
- Loops and Conditional Statements
- Methods

## How to Run

1. Open the `Task-1-Student-Grade-Management` folder in the terminal.
2. Compile:

   `javac *.java`

3. Run:

   `java GradeManager`

---

# Task 2 – Bank Account & ATM Simulation Engine

## Project Overview

A console-based banking application that simulates ATM operations using Java. It demonstrates inheritance, polymorphism, abstraction, and custom exception handling.

## Features

- Savings Account and Checking Account.
- PIN authentication with a maximum of three attempts.
- Balance inquiry.
- Deposit and withdrawal operations.
- Overdraft facility for Checking Accounts.
- Interest calculation for Savings Accounts.
- Transaction history with timestamps and resulting balances.
- Custom exception handling for invalid PINs and insufficient funds.
- Input validation.

## Concepts Used

- Inheritance
- Encapsulation
- Abstraction
- Runtime Polymorphism
- Method Overriding
- ArrayList
- LocalDateTime
- Custom Exceptions
- Exception Handling

## How to Run

1. Open the `Task-2-Bank-Account-ATM` folder in the terminal.
2. Compile:

   `javac *.java`

3. Run:

   `java ATM`

## Sample Login Details

- PIN: `1234`
- Initial Balance: ₹10,000
- Savings Interest Rate: 5%
- Checking Overdraft Limit: ₹5,000

---

## Repository Structure

```text
Datheon_Java_Internship/
├── Task-1-Student-Grade-Management/
│   ├── Student.java
│   └── GradeManager.java
├── Task-2-Bank-Account-ATM/
│   ├── Account.java
│   ├── SavingsAccount.java
│   ├── CheckingAccount.java
│   ├── Customer.java
│   ├── ATM.java
│   ├── Transaction.java
│   ├── InsufficientFundsException.java
│   └── InvalidPINException.java
├── README.md
└── .gitignore
```

## Note

These projects are developed for educational purposes as part of Java programming practice and internship tasks. The ATM application is a simulation and does not implement production-grade banking security.