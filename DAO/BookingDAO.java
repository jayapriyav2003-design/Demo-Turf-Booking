package DAO;

import DBconnection.Dbconnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class BookingDAO
{

    public boolean createBooking(int userId, int slotId) {

        String sql = "INSERT INTO booking (user_id, slot_id) VALUES (?, ?)";

        try (Connection con = Dbconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, slotId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Booking Created Successfully ");
                return true;
            }

        } catch (Exception e) {
            System.out.println(e);
        }

        return false;
    }
}