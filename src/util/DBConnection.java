package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// utility class to handle database connection
// change the URL, USERNAME, PASSWORD below according to your setup

public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/student_management_db";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "root";

    // private constructor so no one creates object of this class
    private DBConnection() {
    }

    // returns a connection to the database
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("PostgreSQL JDBC Driver not found!");
            System.out.println("Make sure you have added the postgresql jar to classpath.");
            throw new SQLException("Driver not found", e);
        }

        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
