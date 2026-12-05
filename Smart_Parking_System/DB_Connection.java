package Smart_Parking_System;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB_Connection {
    private static final String URL = "jdbc:mysql://localhost:3306/smart_parking_db";
    private static final String USER = "root";
    private static final String PASSWORD = "asdfghjkl098?";

    private static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
