package bl;

/**
 * Represents a Vehicle in the system.
 * Used in UC-13: Scan Vehicle License Plate
 * Demonstrates Encapsulation - all fields private with getters.
 */
public class Vehicle {
    private String plateNumber;
    private String ownerName;
    private String vehicleType;
    private String model;
    private String bookingId;
    private String bookingDate;
    private String startTime;
    private String endTime;
    private String slotNumber;
    private String zone;
    private boolean hasActiveBooking;

    public Vehicle(String plateNumber, String ownerName, String vehicleType,
                   String model, String bookingId, String bookingDate,
                   String startTime, String endTime, String slotNumber,
                   String zone, boolean hasActiveBooking) {
        this.plateNumber = plateNumber;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.model = model;
        this.bookingId = bookingId;
        this.bookingDate = bookingDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.slotNumber = slotNumber;
        this.zone = zone;
        this.hasActiveBooking = hasActiveBooking;
    }

    public String getPlateNumber() { return plateNumber; }
    public String getOwnerName() { return ownerName; }
    public String getVehicleType() { return vehicleType; }
    public String getModel() { return model; }
    public String getBookingId() { return bookingId; }
    public String getBookingDate() { return bookingDate; }
    public String getStartTime() { return startTime; }
    public String getEndTime() { return endTime; }
    public String getSlotNumber() { return slotNumber; }
    public String getZone() { return zone; }
    public boolean isHasActiveBooking() { return hasActiveBooking; }
}