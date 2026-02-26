package DAO;

import DBconnection.Dbconnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SlotDAO {

    public boolean isSlotAvailable(int slotId) {

        try {
            Connection con = Dbconnection.getConnection();
            String sql = "SELECT status FROM slots WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, slotId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("status").equals("AVAILABLE");
            }

        } catch (Exception e) {
            System.out.println(e);
        }

        return false;
    }

    public void bookSlot(int slotId) {

        try {
            Connection con = Dbconnection.getConnection();
            String sql = "UPDATE slots SET status='BOOKED' WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, slotId);

            ps.executeUpdate();
            System.out.println("Slot Updated to BOOKED");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}