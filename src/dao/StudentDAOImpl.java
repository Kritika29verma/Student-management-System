package dao;

import model.Student;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * StudentDAOImpl.java - Implementation of StudentDAO interface
 *
 * Contains the actual JDBC code that talks to the MySQL database.
 * Every method uses PreparedStatement to prevent SQL injection attacks.
 *
 * OOP Principle applied: POLYMORPHISM (via interface implementation)
 * - This class provides concrete implementations for all abstract methods
 *   declared in the StudentDAO interface.
 */
public class StudentDAOImpl implements StudentDAO {

    // ==================== SQL Queries (constants) ====================
    private static final String INSERT_SQL =
            "INSERT INTO students (name, email, course, age) VALUES (?, ?, ?, ?)";

    private static final String SELECT_ALL_SQL =
            "SELECT id, name, email, course, age FROM students";

    private static final String SELECT_BY_ID_SQL =
            "SELECT id, name, email, course, age FROM students WHERE id = ?";

    private static final String UPDATE_SQL =
            "UPDATE students SET name = ?, email = ?, course = ?, age = ? WHERE id = ?";

    private static final String DELETE_SQL =
            "DELETE FROM students WHERE id = ?";

    // ==================== CRUD Methods ====================

    /**
     * Adds a new student to the database.
     */
    @Override
    public boolean addStudent(Student student) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(INSERT_SQL)) {

            // Set parameters in the PreparedStatement (index starts at 1)
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setString(3, student.getCourse());
            pstmt.setInt(4, student.getAge());

            // executeUpdate() returns the number of rows affected
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("[ERROR] Failed to add student: " + e.getMessage());
            return false;
        }
    }

    /**
     * Retrieves all students from the database.
     */
    @Override
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = pstmt.executeQuery()) {

            // Iterate through each row in the result set
            while (rs.next()) {
                Student student = mapResultSetToStudent(rs);
                students.add(student);
            }

        } catch (SQLException e) {
            System.out.println("[ERROR] Failed to retrieve students: " + e.getMessage());
        }

        return students;
    }

    /**
     * Retrieves a single student by their ID.
     */
    @Override
    public Student getStudentById(int id) {
        Student student = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(SELECT_BY_ID_SQL)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                // If a row is found, map it to a Student object
                if (rs.next()) {
                    student = mapResultSetToStudent(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("[ERROR] Failed to search student: " + e.getMessage());
        }

        return student;
    }

    /**
     * Updates an existing student's details.
     */
    @Override
    public boolean updateStudent(Student student) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(UPDATE_SQL)) {

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setString(3, student.getCourse());
            pstmt.setInt(4, student.getAge());
            pstmt.setInt(5, student.getId());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("[ERROR] Failed to update student: " + e.getMessage());
            return false;
        }
    }

    /**
     * Deletes a student from the database by their ID.
     */
    @Override
    public boolean deleteStudent(int id) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(DELETE_SQL)) {

            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("[ERROR] Failed to delete student: " + e.getMessage());
            return false;
        }
    }

    // ==================== Helper Method ====================

    /**
     * Maps a single row from the ResultSet to a Student object.
     * This avoids code duplication across methods that read from the database.
     *
     * @param rs the current row of the ResultSet
     * @return a fully populated Student object
     * @throws SQLException if a column cannot be read
     */
    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("course"),
                rs.getInt("age")
        );
    }
}
