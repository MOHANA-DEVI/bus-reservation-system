package service;

import dao.*;
import model.Booking;
import util.DBConnection;
import java.sql.Connection;

public class ReservationService {

    BusDAO busDAO = new BusDAO();
    BookingDAO bookingDAO = new BookingDAO();

    public boolean checkAvailability(int busId) throws Exception {
        return busDAO.getAvailableSeats(busId) > 0;
    }

    public void bookTicket(Booking booking) throws Exception {

        Connection con = DBConnection.getConnection();
        String name = booking.getPassengerName();

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Passenger name is required");
        }
        if(booking.getSource().equalsIgnoreCase(booking.getDestination())){
            throw new IllegalArgumentException("source and destination cannot be same");
        }
        try {
            con.setAutoCommit(false);

            bookingDAO.saveBooking(con, booking);
            busDAO.decreaseSeat(con, booking.getBusId());

            con.commit();

            System.out.println("\n🎫 BOOKING CONFIRMED");
            System.out.println("-------------------------");
            System.out.println("Passenger : " + booking.getPassengerName());
            System.out.println("From      : " + booking.getSource());
            System.out.println("To        : " + booking.getDestination());
            System.out.println("Bus Time  : " + booking.getBusTime());
            System.out.println("Seat No   : " + booking.getSeatNumber());
            System.out.println("-------------------------");

        } catch (Exception e) {
            con.rollback();
            throw e;
        } finally {
            con.close();
        }
    }

    public void updateBooking(int bookingId, int newSeat) throws Exception {
        bookingDAO.updateSeat(bookingId, newSeat);
        System.out.println("✅ Booking updated successfully");
    }

    public void cancelBooking(int bookingId, int busId) throws Exception {
        bookingDAO.deleteBooking(bookingId);
        busDAO.increaseSeat(busId);
        System.out.println("❌ Booking cancelled");
    }
}
