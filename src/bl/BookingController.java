package bl;

import db.BookingDAO;
import db.NotificationDAO;
import db.VehicleDAO;
import java.util.List;

/**
 * Controller class for handling all booking-related operations.
 *
 * GRASP Patterns applied:
 * - Controller: This class handles all system events related to bookings
 *   and notifications. It sits between UI and DB layers.
 * - Information Expert: Each operation is handled by the class that has
 *   the most information about it.
 * - Creator: BookingController creates and manages Booking objects.
 * - Low Coupling: UI never talks to DB directly, always through this controller.
 * - High Cohesion: This class only handles booking-related responsibilities.
 *
 * GoF Patterns applied:
 * - Singleton: DBConnection is a singleton (only one DB connection).
 * - Observer: NotificationDAO observes violations and notifies owners.
 */
public class BookingController {

    // DAO objects - Low Coupling (UI doesn't touch DB directly)
    private BookingDAO bookingDAO;
    private NotificationDAO notificationDAO;
    private VehicleDAO vehicleDAO;

    // Constructor - Creator pattern
    public BookingController() {
        this.bookingDAO = new BookingDAO();
        this.notificationDAO = new NotificationDAO();
        this.vehicleDAO = new VehicleDAO();
    }

    /**
     * UC-12: Get booking history for a vehicle owner.
     * Information Expert - BookingDAO knows everything about bookings.
     * @param ownerId the ID of the vehicle owner
     * @return list of bookings
     */
    public List<Booking> getBookingHistory(int ownerId) {
        // Input validation - Non-functional requirement
        if (ownerId <= 0) {
            throw new IllegalArgumentException("Invalid owner ID!");
        }
        return bookingDAO.getBookingHistory(ownerId);
    }

    /**
     * UC-15: Get all notifications for a vehicle owner.
     * @param ownerId the ID of the vehicle owner
     * @return list of notifications
     */
    public List<Notification> getNotifications(int ownerId) {
        if (ownerId <= 0) {
            throw new IllegalArgumentException("Invalid owner ID!");
        }
        return notificationDAO.getNotifications(ownerId);
    }

    /**
     * UC-15: Mark a notification as read.
     * @param notifId the ID of the notification
     */
    public void markNotificationAsRead(int notifId) {
        if (notifId <= 0) {
            throw new IllegalArgumentException("Invalid notification ID!");
        }
        notificationDAO.markAsRead(notifId);
    }

    /**
     * UC-13: Scan a vehicle license plate.
     * @param plateNumber the plate number to scan
     * @return Vehicle object with booking details
     */
    public Vehicle scanPlate(String plateNumber) {
        // Input validation - Non-functional requirement
        if (plateNumber == null || plateNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Plate number cannot be empty!");
        }
        return vehicleDAO.scanPlate(plateNumber.trim().toUpperCase());
    }
}