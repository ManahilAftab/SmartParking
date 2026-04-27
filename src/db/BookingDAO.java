package db;

import bl.Booking;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    private Connection connection;

    public BookingDAO() {
        connection = DBConnection.getInstance().getConnection();
    }

    // Get all bookings for a specific owner
    public List<Booking> getBookingHistory(int ownerId) {
        List<Booking> bookings = new ArrayList<>();

        String query = "SELECT b.booking_id, b.booking_date, b.start_time, " +
                "b.end_time, b.status, p.slot_number, p.zone " +
                "FROM bookings b " +
                "JOIN parking_slots p ON b.slot_id = p.slot_id " +
                "WHERE b.owner_id = ? " +
                "ORDER BY b.booking_date DESC";

        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setInt(1, ownerId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Booking booking = new Booking(
                        rs.getInt("booking_id"),
                        rs.getString("booking_date"),
                        rs.getString("start_time"),
                        rs.getString("end_time"),
                        rs.getString("status"),
                        rs.getString("slot_number"),
                        rs.getString("zone")
                );
                bookings.add(booking);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching bookings: " + e.getMessage());
        }

        return bookings;
    }
}