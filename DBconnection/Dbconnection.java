package DBconnection;

import com.mysql.cj.x.protobuf.MysqlxCrud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Dbconnection
{

    static String username = "root";
    static String url = "jdbc:mysql://localhost:3306/DemoTurfBooking";
    static String password = "Jm@1127";

    public static Connection getConnection() throws SQLException

    {
        return DriverManager.getConnection(url,username,password);
    }

}
