package utils;
import java.sql.Connection;
import java.sql.DriverManager;

public class DataConnectionConfigure {
    public static Connection getConnection() {
        try {
            String url = "jdbc:postgresql://localhost:5432/user_db";
            String username = "postgres";
            String password = "sancluvssandwiches";
            return DriverManager.getConnection(
                    url,
                    username,
                    password
            );
        } catch (Exception e) {
            System.out.println("Error during Establishing Connection");
        }
        return null;
    }
}
