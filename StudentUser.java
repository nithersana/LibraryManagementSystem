/**
 * StudentUser.java
 * Demonstrates:
 * - Inheritance (extends User)
 * - Method Overriding (@Override displayUserDetails)
 * - Constructor Overloading with super()
 * - Encapsulation (private fields with getters/setters)
 */
public class StudentUser extends User {
    // Private variables specific to StudentUser
    private String department;
    private int borrowedBooksCount;

    // Constructor with 2 parameters (Constructor Overloading)
    public StudentUser(int userId, String name) {
        super(userId, name); // Call parent class (User) constructor
        this.department = "General";
        this.borrowedBooksCount = 0;
        this.role = "Student Member"; // Accessing default-modifier field from User
    }

    // Constructor with 3 parameters (Constructor Overloading)
    public StudentUser(int userId, String name, String department) {
        super(userId, name); // Call parent class (User) constructor
        this.department = department;
        this.borrowedBooksCount = 0;
        this.role = "Student Member";
    }

    // Getters and Setters
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getBorrowedBooksCount() {
        return borrowedBooksCount;
    }

    public void incrementBorrowedCount() {
        borrowedBooksCount++;
    }

    public void decrementBorrowedCount() {
        if (borrowedBooksCount > 0) {
            borrowedBooksCount--;
        }
    }

    // Method Overriding: provides concrete implementation of User's abstract method
    @Override
    public void displayUserDetails() {
        System.out.println("----------------------------------------");
        System.out.println("User ID        : " + userId);
        System.out.println("Name           : " + name);
        System.out.println("Role           : " + role);
        System.out.println("Department     : " + department);
        System.out.println("Books Borrowed : " + borrowedBooksCount);
        System.out.println("----------------------------------------");
    }
}
