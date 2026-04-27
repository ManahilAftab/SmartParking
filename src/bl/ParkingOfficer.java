package bl;

/**
 * Represents a Parking Officer in the system.
 * Extends User class and demonstrates Inheritance and Polymorphism.
 * UC-13: Scan Vehicle License Plate
 */
public class ParkingOfficer extends User {

    private String badgeNumber;

    // Constructor
    public ParkingOfficer(int userId, String name, String email,
                          String password, String badgeNumber) {
        // Call parent constructor - Inheritance
        super(userId, name, email, password);
        this.badgeNumber = badgeNumber;
    }

    // Implementing abstract methods - Polymorphism
    @Override
    public String getRole() {
        return "Parking Officer";
    }

    @Override
    public String getDashboardTitle() {
        return "Officer Dashboard 👮";
    }

    // Getter
    public String getBadgeNumber() { return badgeNumber; }
}
