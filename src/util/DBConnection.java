package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection.java - Database Utility Class
 *
 * Responsible for establishing and returning a connection to the PostgreSQL database.
 * All database credentials are centralized here so that if anything changes
 * (e.g., password, port, database name), only this file needs to be updated.
 *
 * Design Pattern applied: Utility Class
 * - All members are static.
 * - Private constructor prevents instantiation.
 */
public class DBConnection {

    // ==================== Database Configuration ====================
    // Update these values to match your local PostgreSQL setup.

    private static final String URL = "jdbc:postgresql://localhost:5432/student_management_db";
    private static final String USERNAME = "postgres";   // <-- Change if needed
    private static final String PASSWORD = "root";        // <-- Change to your PostgreSQL password

    // ==================== Private Constructor ====================

    /**
     * Prevents creating objects of this utility class.
     */
    private DBConnection() {
        // No instances allowed
    }

    // ==================== Get Connection ====================

    /**
     * Creates and returns a new Connection to the PostgreSQL database.
     *
     * Uses DriverManager.getConnection() which is part of core JDBC.
     * The PostgreSQL JDBC driver must be on the classpath.
     *
     * @return a live Connection object
     * @throws SQLException if the connection cannot be established
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Explicitly load the PostgreSQL JDBC driver class.
            // This is optional in JDBC 4.0+ (Java 6+), but included
            // for clarity and backward compatibility.
            Class.forName("org.postgresql.Driver");

        } catch (ClassNotFoundException e) {
            System.out.println("=====================================================");
            System.out.println("[ERROR] PostgreSQL JDBC Driver not found!");
            System.out.println("Make sure postgresql-x.x.x.jar is in the classpath.");
            System.out.println("=====================================================");
            throw new SQLException("PostgreSQL Driver not found", e);
        }

        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
