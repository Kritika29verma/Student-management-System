package dao;

import model.Student;
import java.util.List;

/**
 * StudentDAO.java - Data Access Object Interface
 *
 * Defines the contract (blueprint) for all database operations
 * related to the Student entity.
 *
 * OOP Principle applied: ABSTRACTION
 * - The interface hides the "how" (SQL queries, JDBC calls).
 * - Any class that implements this interface must provide the "how".
 * - This makes it easy to swap implementations (e.g., MySQL -> PostgreSQL)
 *   without changing the rest of the application.
 */
public interface StudentDAO {

    /**
     * Inserts a new student record into the database.
     *
     * @param student the Student object to be added
     * @return true if the student was added successfully, false otherwise
     */
    boolean addStudent(Student student);

    /**
     * Retrieves all student records from the database.
     *
     * @return a List of all Student objects
     */
    List<Student> getAllStudents();

    /**
     * Retrieves a single student record by its ID.
     *
     * @param id the student's unique identifier
     * @return the Student object if found, or null if not found
     */
    Student getStudentById(int id);

    /**
     * Updates an existing student record in the database.
     *
     * @param student the Student object with updated fields
     * @return true if the update was successful, false otherwise
     */
    boolean updateStudent(Student student);

    /**
     * Deletes a student record from the database by its ID.
     *
     * @param id the student's unique identifier
     * @return true if the deletion was successful, false otherwise
     */
    boolean deleteStudent(int id);
}
