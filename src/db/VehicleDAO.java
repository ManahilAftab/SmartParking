package db;

import bl.Vehicle;
import java.sql.*;

public class VehicleDAO {

    private Connection connection;

    public VehicleDAO() {
        connection = DBConnection.getInstance().getConnection();
    }

    /**
     * UC-13: Scan a vehicle by plate number
     * @param plateNumber the plate to search
     * @return Vehicle object or null if not found
     */
    public Vehicle scanPlate(String plateNumber) {
        String query = "SELECT v.plate_number, v.vehicle_type, v.model, " +
                "vo.name, b.booking_id, b.booking_date, " +
                "b.start_time, b.end_time, b.status, " +
                "p.slot_number, p.zone " +
                "FROM vehicles v " +
                "JOIN vehicle_owners vo ON v.owner_id = vo.owner_id " +
                "LEFT JOIN bookings b ON v.vehicle_id = b.vehicle_id " +
                "AND b.status = 'active' " +
                "LEFT JOIN parking_slots p ON b.slot_id = p.slot_id " +
                "WHERE v.plate_number = ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setString(1, plateNumber);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String bookingId = rs.getString("booking_id");
                return new Vehicle(
                        rs.getString("plate_number"),
                        rs.getString("name"),
                        rs.getString("vehicle_type"),
                        rs.getString("model"),
                        bookingId,
                        rs.getString("booking_date"),
                        rs.getString("start_time"),
                        rs.getString("end_time"),
                        rs.getString("slot_number"),
                        rs.getString("zone"),
                        bookingId != null
                );
            }
        } catch (SQLException e) {
            System.out.println("Scan error: " + e.getMessage());
        }
        return null;
    }
}