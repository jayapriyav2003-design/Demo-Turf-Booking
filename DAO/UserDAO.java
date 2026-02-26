package DAO;

import DBconnection.Dbconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO
{
   // static String password = "1546";


    public void Register(String email,String password) throws SQLException

    {
        Connection connection = Dbconnection.getConnection();
        System.out.println("Successfully connected");


        String Sqlquery = "INSERT INTO users (email, password) VALUES ('" + email + "','" + password + "')";
        PreparedStatement ps = connection.prepareStatement(Sqlquery);

        ps.execute();
        connection.close();


    }

    public int login(String email, String password) {

        String sql = "SELECT id FROM users WHERE email=? AND password=?";

        try (Connection con = Dbconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");   // return actual user id
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return -1;
    }




    }




