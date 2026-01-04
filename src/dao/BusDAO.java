package dao;

import util.DBConnection;
import java.sql.*;

public class BusDAO {

    public int getAvailableSeats(int busId) throws SQLException {
        String query = "SELECT available_seats FROM bus WHERE bus_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, busId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getInt("available_seats");
        }
        return 0;
    }

    public void decreaseSeat(Connection con, int busId) throws SQLException {
        String query = "UPDATE bus SET available_seats = available_seats - 1 WHERE bus_id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, busId);
        ps.executeUpdate();
    }

    public void increaseSeat(int busId) throws SQLException {
        Connection con = DBConnection.getConnection();
        String query = "UPDATE bus SET available_seats = available_seats + 1 WHERE bus_id=?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, busId);
        ps.executeUpdate();
    }
}
