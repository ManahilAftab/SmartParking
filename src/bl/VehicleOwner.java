package bl;

/**
 * Represents a Vehicle Owner in the system.
 * Extends User class and demonstrates Inheritance and Polymorphism.
 * UC-12: View Booking History
 * UC-15: Receive Violation Notifications
 */
public class VehicleOwner extends User {

    private String phone;

    // Constructor
    public VehicleOwner(int userId, String name, String email,
                        String password, String phone) {
        // Call parent constructor - Inheritance
        super(userId, name, email, password);
        this.phone = phone;
    }

    // Implementing abstract methods - Polymorphism
    @Override
    public String getRole() {
        return "Vehicle Owner";
    }

    @Override
    public String getDashboardTitle() {
        return "Welcome, " + getName() + "! 👋";
    }

    // Getter
    public String getPhone() { return phone; }
}