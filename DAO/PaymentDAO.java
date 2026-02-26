package DAO;

import DBconnection.Dbconnection;
import Model.Payment;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PaymentDAO {

    public boolean savePayment(int userId, double amount, Payment payment, String status) {

        String sql = "INSERT INTO payments (user_id, amount, payment_type, status) VALUES (?, ?, ?, ?)";

        try (Connection con = Dbconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setDouble(2, amount);
            ps.setString(3, payment.getPaymentType());
            ps.setString(4, status);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Payment Saved Successfully ");
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}