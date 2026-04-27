package bl;

public class Booking {
    private int bookingId;
    private String bookingDate;
    private String startTime;
    private String endTime;
    private String status;
    private String slotNumber;
    private String zone;

    public Booking(int bookingId, String bookingDate, String startTime,
                   String endTime, String status, String slotNumber, String zone) {
        this.bookingId = bookingId;
        this.bookingDate = bookingDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
        this.slotNumber = slotNumber;
        this.zone = zone;
    }

    public int getBookingId() { return bookingId; }
    public String getBookingDate() { return bookingDate; }
    public String getStartTime() { return startTime; }
    public String getEndTime() { return endTime; }
    public String getStatus() { return status; }
    public String getSlotNumber() { return slotNumber; }
    public String getZone() { return zone; }
}