package main;

import dao.StudentDAO;
import dao.StudentDAOImpl;
import model.Student;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * MainApp.java - Entry Point of the Application
 *
 * Provides a menu-driven console interface that allows the user to
 * perform CRUD operations on student records.
 *
 * Separation of Concerns:
 * - This class handles ONLY user interaction (input/output).
 * - All database logic is delegated to the DAO layer.
 * - Data is carried using the Student model.
 */
public class MainApp {

    // DAO reference (interface type for loose coupling)
    private static final StudentDAO studentDAO = new StudentDAOImpl();

    // Single Scanner instance for the entire application
    private static final Scanner scanner = new Scanner(System.in);

    // ==================== Main Method ====================

    public static void main(String[] args) {

        System.out.println("=====================================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM (Java + JDBC)       ");
        System.out.println("=====================================================");

        boolean running = true;

        // Menu loop - keeps running until user chooses to exit
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    searchStudentById();
                    break;
                case 6:
                    running = false;
                    System.out.println("\nThank you for using Student Management System!");
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("\n[WARNING] Invalid choice! Please enter a number between 1 and 6.");
            }
        }

        scanner.close();
    }

    // ==================== Menu Display ====================

    /**
     * Prints the main menu options to the console.
     */
    private static void displayMenu() {
        System.out.println("\n-----------------------------------------------------");
        System.out.println("                    MAIN MENU                        ");
        System.out.println("-----------------------------------------------------");
        System.out.println("  1. Add Student");
        System.out.println("  2. View All Students");
        System.out.println("  3. Update Student");
        System.out.println("  4. Delete Student");
        System.out.println("  5. Search Student by ID");
        System.out.println("  6. Exit");
        System.out.println("-----------------------------------------------------");
    }

    // ==================== 1. Add Student ====================

    /**
     * Collects student details from the user and adds the student to the database.
     */
    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");

        String name   = getStringInput("Enter Name   : ");
        String email  = getStringInput("Enter Email  : ");
        String course = getStringInput("Enter Course : ");
        int age       = getIntInput("Enter Age    : ");

        // Validate age range
        if (age < 1 || age > 150) {
            System.out.println("[WARNING] Invalid age. Please enter an age between 1 and 150.");
            return;
        }

        // Create Student object using parameterized constructor (without id)
        Student student = new Student(name, email, course, age);

        // Delegate to DAO layer
        if (studentDAO.addStudent(student)) {
            System.out.println("[SUCCESS] Student added successfully!");
        } else {
            System.out.println("[FAILURE] Could not add student. Please try again.");
        }
    }

    // ==================== 2. View All Students ====================

    /**
     * Retrieves and displays all students in a formatted table.
     */
    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");

        List<Student> students = studentDAO.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found in the database.");
            return;
        }

        // Print table header
        printTableHeader();

        // Print each student row (uses Student's toString method)
        for (Student student : students) {
            System.out.println(student);
        }

        // Print table footer
        printTableFooter();

        System.out.println("Total students: " + students.size());
    }

    // ==================== 3. Update Student ====================

    /**
     * Updates an existing student's details.
     * First searches for the student by ID, then asks for new values.
     */
    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");

        int id = getIntInput("Enter Student ID to update: ");

        // First, check if the student exists
        Student existing = studentDAO.getStudentById(id);
        if (existing == null) {
            System.out.println("[NOT FOUND] No student found with ID: " + id);
            return;
        }

        // Show current details
        System.out.println("Current details:");
        printTableHeader();
        System.out.println(existing);
        printTableFooter();

        // Collect new details
        System.out.println("\nEnter new details (press Enter to keep current value):");

        String name = getStringInputOptional("New Name   [" + existing.getName() + "]  : ");
        String email = getStringInputOptional("New Email  [" + existing.getEmail() + "] : ");
        String course = getStringInputOptional("New Course [" + existing.getCourse() + "]: ");
        String ageStr = getStringInputOptional("New Age    [" + existing.getAge() + "]    : ");

        // Use new value if provided, otherwise keep old value
        if (!name.isEmpty()) existing.setName(name);
        if (!email.isEmpty()) existing.setEmail(email);
        if (!course.isEmpty()) existing.setCourse(course);
        if (!ageStr.isEmpty()) {
            try {
                int newAge = Integer.parseInt(ageStr);
                if (newAge < 1 || newAge > 150) {
                    System.out.println("[WARNING] Invalid age. Keeping the old value.");
                } else {
                    existing.setAge(newAge);
                }
            } catch (NumberFormatException e) {
                System.out.println("[WARNING] Invalid age input. Keeping the old value.");
            }
        }

        // Delegate to DAO layer
        if (studentDAO.updateStudent(existing)) {
            System.out.println("[SUCCESS] Student updated successfully!");
        } else {
            System.out.println("[FAILURE] Could not update student. Please try again.");
        }
    }

    // ==================== 4. Delete Student ====================

    /**
     * Deletes a student by their ID after confirmation.
     */
    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");

        int id = getIntInput("Enter Student ID to delete: ");

        // First, check if the student exists
        Student existing = studentDAO.getStudentById(id);
        if (existing == null) {
            System.out.println("[NOT FOUND] No student found with ID: " + id);
            return;
        }

        // Show the student to be deleted
        System.out.println("Student to be deleted:");
        printTableHeader();
        System.out.println(existing);
        printTableFooter();

        // Ask for confirmation
        String confirm = getStringInput("Are you sure you want to delete? (yes/no): ");
        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println("Delete operation cancelled.");
            return;
        }

        // Delegate to DAO layer
        if (studentDAO.deleteStudent(id)) {
            System.out.println("[SUCCESS] Student deleted successfully!");
        } else {
            System.out.println("[FAILURE] Could not delete student. Please try again.");
        }
    }

    // ==================== 5. Search Student by ID ====================

    /**
     * Searches for a student by their ID and displays the result.
     */
    private static void searchStudentById() {
        System.out.println("\n--- Search Student by ID ---");

        int id = getIntInput("Enter Student ID: ");

        Student student = studentDAO.getStudentById(id);

        if (student != null) {
            System.out.println("Student found:");
            printTableHeader();
            System.out.println(student);
            printTableFooter();
        } else {
            System.out.println("[NOT FOUND] No student found with ID: " + id);
        }
    }

    // ==================== Input Helpers ====================

    /**
     * Reads an integer from the console with input validation.
     * Keeps asking until a valid integer is entered.
     *
     * @param prompt the message to display before reading input
     * @return a valid integer entered by the user
     */
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine(); // consume the leftover newline character
                return value;
            } catch (InputMismatchException e) {
                System.out.println("[WARNING] Please enter a valid number.");
                scanner.nextLine(); // clear the invalid input from the buffer
            }
        }
    }

    /**
     * Reads a non-empty string from the console.
     * Keeps asking until a non-empty value is entered.
     *
     * @param prompt the message to display before reading input
     * @return a non-empty string entered by the user
     */
    private static String getStringInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("[WARNING] This field cannot be empty. Please try again.");
        }
    }

    /**
     * Reads a string from the console that may be empty.
     * Used for the update operation where pressing Enter keeps the current value.
     *
     * @param prompt the message to display before reading input
     * @return the string entered (may be empty)
     */
    private static String getStringInputOptional(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // ==================== Table Formatting Helpers ====================

    /**
     * Prints the header row of the student table.
     */
    private static void printTableHeader() {
        System.out.println("+-------+----------------------+---------------------------+----------------------+------+");
        System.out.printf("| %-5s | %-20s | %-25s | %-20s | %-4s |%n",
                "ID", "NAME", "EMAIL", "COURSE", "AGE");
        System.out.println("+-------+----------------------+---------------------------+----------------------+------+");
    }

    /**
     * Prints the footer border of the student table.
     */
    private static void printTableFooter() {
        System.out.println("+-------+----------------------+---------------------------+----------------------+------+");
    }
}
