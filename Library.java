import java.util.ArrayList;

/**
 * Library.java
 * Demonstrates:
 * - Implementing an Interface (LibraryOperations)
 * - Using ArrayList to store and manage Book objects
 * - Encapsulation and Access Modifiers
 */
public class Library implements LibraryOperations {
    // Private ArrayList to store books (Encapsulation)
    private ArrayList<Book> books;

    // Default (package-private) variable
    String libraryName = "Campus Central Library";

    // Constructor: initializes the book list with sample books
    public Library() {
        books = new ArrayList<>();
        // Pre-load sample books for easy testing
        books.add(new Book(101, "Effective Java", "Joshua Bloch"));
        books.add(new Book(102, "Clean Code", "Robert C. Martin"));
        books.add(new Book(103, "Head First Java", "Kathy Sierra"));
    }

    // Helper method (private) to find a book by ID
    private Book findBookById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        return null;
    }

    // Interface method: Add a new book
    @Override
    public void addBook(Book book) {
        if (findBookById(book.getBookId()) != null) {
            System.out.println("Error: A book with ID " + book.getBookId() + " already exists.");
            return;
        }
        books.add(book);
        System.out.println("Success: Book \"" + book.getTitle() + "\" added to the library.");
    }

    // Display all books in the library
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("The library currently has no books.");
            return;
        }
        System.out.println("\n--- " + libraryName + " : Book Catalog ---");
        for (Book book : books) {
            book.displayBookDetails();
        }
    }

    // Search for a book by ID
    public void searchBook(int bookId) {
        Book book = findBookById(bookId);
        if (book != null) {
            System.out.println("Book Found:");
            book.displayBookDetails();
        } else {
            System.out.println("Error: No book found with ID " + bookId + ".");
        }
    }

    // Interface method: Borrow a book
    @Override
    public void borrowBook(int bookId, StudentUser user) {
        Book book = findBookById(bookId);
        if (book == null) {
            System.out.println("Error: Book with ID " + bookId + " does not exist.");
            return;
        }
        if (!book.isAvailable()) {
            System.out.println("Error: Book \"" + book.getTitle() + "\" is currently unavailable (already borrowed).");
            return;
        }
        book.setAvailable(false);
        user.incrementBorrowedCount();
        System.out.println("Success: " + user.getName() + " borrowed \"" + book.getTitle() + "\".");
    }

    // Interface method: Return a borrowed book
    @Override
    public void returnBook(int bookId, StudentUser user) {
        Book book = findBookById(bookId);
        if (book == null) {
            System.out.println("Error: Book with ID " + bookId + " does not exist.");
            return;
        }
        if (book.isAvailable()) {
            System.out.println("Error: Book \"" + book.getTitle() + "\" was not borrowed.");
            return;
        }
        book.setAvailable(true);
        user.decrementBorrowedCount();
        System.out.println("Success: " + user.getName() + " returned \"" + book.getTitle() + "\".");
    }
}
