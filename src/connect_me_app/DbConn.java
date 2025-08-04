package connect_me_app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// 🟢 Abstraction: Hide complex DB connection logic
public class DbConn {
    private static Connection connection;

    public static Connection getConnection() {
        try {
            // 🟢 Reconnect if null or closed
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/connect_me_db?serverTimezone=UTC",
                    "root",
                    ""
                );
            }
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database connection error: " + e.getMessage());
        }
        return connection;
    }
}

