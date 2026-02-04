> **Note:** This is a legacy academic project from 2024.
> > It is preserved here to demonstrate the logic and functionality developed during my coursework.

# Library Management System

A simple CLI library management system for managing library patrons, books, and transactions. It was built as part of the academic coursework for **UNITAR International University**.

---

## Academic Context

| Attribute       | Details                                          |
| :-------------- | :----------------------------------------------- |
| **Institution** | UNITAR International University, Malaysia        |
| **Programme**   | Bachelor of Information Technology               |
| **Major**       | Software Engineering                             |
| **Course**      | ITWB2053: Object-Oriented Programming (Jan 2024) |
| **Assignment**  | Assignment 1                                     |

## Features

* **Patron Management**: Add and view library patrons
* **Book Management**: Add, view, and search for books
* **Transaction Management**: Borrow and return books with transaction tracking
* **Input Validation**: Regex-based validation for emails, phone numbers, and ISBNs
* **Exception Handling**: Error handling for user inputs and date validation

## Quick Start

### Prerequisites
* [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/)

### Running the Program
1. Clone the repository:
    ```bash
    git clone <repository-url>
    cd path/to/the/cloned/repository
    ```

2. Navigate to the project root directory, compile all Java files, and run the program:
    ```bash
    javac src/*.java && java -cp src Main
    ```

3. Follow the on-screen menu to:
    * Add/view patrons
    * Add/view/search books
    * Borrow/return books
    * View transaction history

## Project Structure

```
src/
├── Main.java         # Main program with menu system
├── Book.java         # Book entity and management
├── Patron.java       # Patron entity and management
├── Transaction.java  # Transaction entity (parent class)
├── Borrow.java       # Borrow transaction (extends Transaction)
├── Return.java       # Return transaction (extends Transaction)
└── Regex.java        # Input validation utilities
```

## Class Overview

* **`Patron`**: Manages library patrons (ID, name, email, phone)
* **`Book`**: Manages books (ID, title, author, genre, publisher, ISBN, status)
* **`Transaction`**: Base class for library transactions
* **`Borrow`** / **`Return`**: Transaction subtypes implementing polymorphism
* **`Regex`**: Validates user inputs with regular expressions

## Exception Handling

The system handles common exceptions:
* `InputMismatchException` - Invalid user input types
* `PatternSyntaxException` - Invalid regex patterns
* `NumberFormatException` - Invalid number formats
* `ParseException` - Invalid date formats
