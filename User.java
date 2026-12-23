/**
 * User.java
 * Demonstrates:
 * - Abstraction using an abstract class and abstract method
 * - Access Modifiers: protected (for subclasses), default/package-private, and public
 * - Encapsulation via getters and setters
 */
public abstract class User {
    // Protected variables: accessible in this class, package, and subclasses (e.g., StudentUser)
    protected int userId;
    protected String name;

    // Default (package-private) access modifier: accessible within the same package
    String role = "Library Member";

    // Default Constructor
    public User() {
        this.userId = 0;
        this.name = "Guest";
    }

    // Parameterized Constructor (Constructor Overloading)
    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    // Public Getters and Setters
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Abstract method: subclasses must provide an implementation (Abstraction)
    public abstract void displayUserDetails();
}
