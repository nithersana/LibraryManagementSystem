/**
 * Book.java
 * Demonstrates:
 * - Classes and Objects
 * - Encapsulation (private fields + public getters/setters)
 * - Constructors and Constructor Overloading
 */
public class Book {
    // Private variables: only accessible within Book class (Encapsulation)
    private int bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    // Default Constructor
    public Book() {
        this.bookId = 0;
        this.title = "Unknown Title";
        this.author = "Unknown Author";
        this.isAvailable = true;
    }

    // Parameterized Constructor (3 arguments) - Constructor Overloading
    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true; // Newly added books are available by default
    }

    // Parameterized Constructor (4 arguments) - Constructor Overloading
    public Book(int bookId, String title, String author, boolean isAvailable) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
    }

    // Public Getters and Setters (Encapsulation)
    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // Helper method to display book details cleanly
    public void displayBookDetails() {
        String status = isAvailable ? "Available" : "Borrowed";
        System.out.printf("ID: %-4d | Title: %-28s | Author: %-20s | Status: %s%n",
                bookId, title, author, status);
    }
}
