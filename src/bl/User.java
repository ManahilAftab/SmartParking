package bl;

/**
 * Abstract base class representing a system user.
 * Demonstrates OOP principles: Abstraction and Inheritance.
 * All user types (VehicleOwner, ParkingOfficer) extend this class.
 */
public abstract class User {

    // Encapsulated fields - private with getters/setters
    private int userId;
    private String name;
    private String email;
    private String password;

    // Constructor
    public User(int userId, String name, String email, String password) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
    }

    // Abstract method - Polymorphism
    // Each subclass implements this differently
    public abstract String getRole();
    public abstract String getDashboardTitle();

    // Getters - Encapsulation
    public int getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    // toString - overriding Object method (Polymorphism)
    @Override
    public String toString() {
        return "User{id=" + userId + ", name=" + name + ", role=" + getRole() + "}";
    }
}