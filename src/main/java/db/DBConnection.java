package db;


import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hotel_db",
                    "root",
                    "@Siri2062"
            );
        } catch (Exception e) {
            System.out.println("DB connection failed: " + e);
            return null;
        }
    }
}
