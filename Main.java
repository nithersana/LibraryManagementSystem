import java.util.Scanner;

/**
 * Main.java
 * Menu-driven console application for the Library Management System.
 * Demonstrates:
 * - Polymorphism (User reference holding StudentUser object)
 * - Exception handling and input validation with Scanner
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();

        // Polymorphism: parent class (User) reference holding child class (StudentUser) object
        User currentUser = new StudentUser(1, "Aarav Sharma", "Computer Science");

        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1:
                    // Add Book
                    int newId = readPositiveInt(scanner, "Enter Book ID: ");
                    String title = readNonEmptyString(scanner, "Enter Book Title: ");
                    String author = readNonEmptyString(scanner, "Enter Book Author: ");
                    Book newBook = new Book(newId, title, author);
                    library.addBook(newBook);
                    break;

                case 2:
                    // Display All Books
                    library.displayAllBooks();
                    break;

                case 3:
                    // Search Book
                    int searchId = readPositiveInt(scanner, "Enter Book ID to search: ");
                    library.searchBook(searchId);
                    break;

                case 4:
                    // Borrow Book
                    int borrowId = readPositiveInt(scanner, "Enter Book ID to borrow: ");
                    library.borrowBook(borrowId, (StudentUser) currentUser);
                    break;

                case 5:
                    // Return Book
                    int returnId = readPositiveInt(scanner, "Enter Book ID to return: ");
                    library.returnBook(returnId, (StudentUser) currentUser);
                    break;

                case 6:
                    // Display User Details (Runtime Polymorphism)
                    currentUser.displayUserDetails();
                    break;

                case 7:
                    // Exit
                    System.out.println("Thank you for using the Library Management System. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 7.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====");
        System.out.println();
        System.out.println("1. Add Book");
        System.out.println("2. Display All Books");
        System.out.println("3. Search Book");
        System.out.println("4. Borrow Book");
        System.out.println("5. Return Book");
        System.out.println("6. Display User Details");
        System.out.println("7. Exit");
        System.out.println();
    }

    // Safely read an integer with exception handling
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    // Safely read a positive integer (> 0)
    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Invalid input. Please enter a positive number greater than 0.");
        }
    }

    // Safely read a non-empty string
    private static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }
}
