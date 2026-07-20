package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * DBConnection - Handles H2 embedded database connection.
 * Automatically creates database and table "employees" if missing.
 */
public class DBConnection {

    // ---- H2 Connection settings (embedded database) ----
    private static final String DB_URL = "jdbc:h2:~/employee_management;MODE=MySQL";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    /**
     * Ensures DB + table exist, then returns a live connection to employee_management.
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Load H2 driver
            Class.forName("org.h2.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("H2 JDBC Driver not found. Add h2 to the classpath.", e);
        }

        // Connect to the database (creates it if it doesn't exist)
        Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD);

        // Create employees table if not exists
        String createTable =
                "CREATE TABLE IF NOT EXISTS employees (" +
                "    employee_id INT PRIMARY KEY AUTO_INCREMENT," +
                "    name VARCHAR(100)," +
                "    department VARCHAR(100)," +
                "    designation VARCHAR(100)," +
                "    salary DOUBLE," +
                "    phone VARCHAR(20)," +
                "    email VARCHAR(100)," +
                "    address TEXT" +
                ")";
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(createTable);
        }

        return conn;
    }
}
