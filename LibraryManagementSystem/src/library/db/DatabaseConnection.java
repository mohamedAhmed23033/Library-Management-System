package library.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import library.logger.Logger;

/**
 * Pattern 1/5 - Singleton Pattern:
 * Ensures a single shared database connection instance throughout the application lifecycle.
 */
public class DatabaseConnection {

    private static volatile DatabaseConnection instance;
    private Connection connection;

    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private DatabaseConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(URL, USER, PASSWORD);
            Logger.getInstance().log("Database connection established successfully.");
        } catch (ClassNotFoundException | SQLException e) {
            Logger.getInstance().log("Database connection failed (running in offline/in-memory mode): " + e.getMessage());
        }
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}
