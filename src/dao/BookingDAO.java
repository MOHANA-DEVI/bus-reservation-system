package dao;

import model.Booking;
import java.sql.*;

public class BookingDAO {

    public void saveBooking(Connection con, Booking booking) throws SQLException {
        String query = "INSERT INTO booking (passenger_name, source, destination, bus_time, seat_number, bus_id) VALUES (?,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, booking.getPassengerName());
        ps.setString(2, booking.getSource());
        ps.setString(3, booking.getDestination());
        ps.setString(4, booking.getBusTime());
        ps.setInt(5, booking.getSeatNumber());
        ps.setInt(6, booking.getBusId());
        ps.executeUpdate();
    }

    public void updateSeat(int bookingId, int newSeat) throws SQLException {
        Connection con = util.DBConnection.getConnection();
        String query = "UPDATE booking SET seat_number=? WHERE booking_id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, newSeat);
        ps.setInt(2, bookingId);
        ps.executeUpdate();
    }

    public void deleteBooking(int bookingId) throws SQLException {
        Connection con = util.DBConnection.getConnection();
        String query = "DELETE FROM booking WHERE booking_id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, bookingId);
        ps.executeUpdate();
    }
}
