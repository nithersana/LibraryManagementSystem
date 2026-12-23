/**
 * LibraryOperations.java
 * Demonstrates:
 * - Interfaces (defines a contract of operations that Library must implement)
 */
public interface LibraryOperations {
    void addBook(Book book);

    void borrowBook(int bookId, StudentUser user);

    void returnBook(int bookId, StudentUser user);
}
