# Library Management System

## Project Introduction
The **Library Management System** is a beginner-friendly, menu-driven Java console application built to demonstrate core **Object-Oriented Programming (OOP)** principles. It allows a student user to view available books, add new books, search for books by ID, borrow books, return borrowed books, and view user details—all without requiring a database or external libraries.

## Objectives
- Design a modular, clean, and reusable Java application using OOP principles.
- Demonstrate how classes, objects, inheritance, abstraction, interfaces, encapsulation, and polymorphism work together in a real-world scenario.
- Handle invalid user inputs gracefully using exception handling and input validation.
- Store and manage book records in memory using `ArrayList`.

## Features
- **Add Book:** Add new books with unique IDs, titles, and authors (prevents duplicate book IDs).
- **Display All Books:** View all books in the library along with their availability status (`Available` / `Borrowed`).
- **Search Book:** Look up any book by its Book ID.
- **Borrow Book:** Borrow an available book and automatically update the user's borrowed count (prevents borrowing already borrowed books).
- **Return Book:** Return a borrowed book and update availability (prevents returning books that were not borrowed).
- **Display User Details:** View student member details including ID, name, role, department, and borrowed book count.
- **Input Validation:** Handles non-numeric inputs, non-positive IDs, and empty strings cleanly without crashing.

## Technologies Used
- **Language:** Java (Standard Edition, JDK 8+)
- **Data Structures:** `java.util.ArrayList`
- **Input Handling:** `java.util.Scanner`
- **External Libraries / Databases:** None

## OOP Concepts Demonstrated

| OOP Concept | Where It Is Implemented | Explanation |
|---|---|---|
| **Classes & Objects** | `Book`, `User`, `StudentUser`, `Library`, `Main` | Blueprints (`Book`, `Library`, etc.) instantiated as objects in `Main.java` and `Library.java`. |
| **Constructors & Overloading** | `Book.java`, `User.java`, `StudentUser.java` | Multiple constructors with different parameter lists (e.g., default, 2-arg, 3-arg, 4-arg). |
| **Encapsulation** | `Book.java`, `StudentUser.java`, `Library.java` | Fields such as `bookId`, `title`, `author`, `isAvailable`, `department`, and `books` are declared `private` and accessed via `public` getters/setters. |
| **Abstraction** | `User.java` | `User` is an `abstract class` declaring the abstract method `displayUserDetails()`. |
| **Inheritance** | `StudentUser.java` | `StudentUser` extends `User`, inheriting `userId`, `name`, and `role`. |
| **Method Overriding & Polymorphism** | `StudentUser.java`, `Main.java` | `StudentUser` overrides `displayUserDetails()`. `Main` uses a `User` reference to hold a `StudentUser` object (`User currentUser = new StudentUser(...)`). |
| **Interfaces** | `LibraryOperations.java`, `Library.java` | `LibraryOperations` defines `addBook`, `borrowBook`, and `returnBook`, which `Library` implements. |
| **Access Modifiers** | All classes | Demonstrates `private` (`bookId`, `books`), `protected` (`userId`, `name` in `User`), `default`/package-private (`role` in `User`, `libraryName` in `Library`), and `public` (methods and classes). |

## Project Structure

```text
LibraryManagementSystem/
├── .gitignore
├── Book.java
├── User.java
├── StudentUser.java
├── LibraryOperations.java
├── Library.java
├── Main.java
└── README.md
```

## Installation and Execution Steps

1. Ensure **Java JDK (8 or higher)** is installed and configured on your system (`javac -version`).
2. Clone or download this repository, then navigate to the project directory:
   ```bash
   cd LibraryManagementSystem
   ```

3. Compile all Java source files:
   ```bash
   javac *.java
   ```

4. Run the application:
   ```bash
   java Main
   ```

## Sample Output

```text
===== LIBRARY MANAGEMENT SYSTEM =====

1. Add Book
2. Display All Books
3. Search Book
4. Borrow Book
5. Return Book
6. Display User Details
7. Exit

Enter your choice: 2

--- Campus Central Library : Book Catalog ---
ID: 101  | Title: Effective Java               | Author: Joshua Bloch         | Status: Available
ID: 102  | Title: Clean Code                   | Author: Robert C. Martin     | Status: Available
ID: 103  | Title: Head First Java              | Author: Kathy Sierra         | Status: Available

===== LIBRARY MANAGEMENT SYSTEM =====

1. Add Book
2. Display All Books
3. Search Book
4. Borrow Book
5. Return Book
6. Display User Details
7. Exit

Enter your choice: 4
Enter Book ID to borrow: 101
Success: Aarav Sharma borrowed "Effective Java".

===== LIBRARY MANAGEMENT SYSTEM =====

1. Add Book
2. Display All Books
3. Search Book
4. Borrow Book
5. Return Book
6. Display User Details
7. Exit

Enter your choice: 7
Thank you for using the Library Management System. Goodbye!
```

## Conclusion
This project demonstrates how Java's Object-Oriented Programming features—encapsulation, inheritance, abstraction, interfaces, and polymorphism—can be combined to build a clean, maintainable, and beginner-friendly console application.
