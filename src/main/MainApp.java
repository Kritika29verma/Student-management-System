package main;

import dao.StudentDAO;
import dao.StudentDAOImpl;
import model.Student;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class MainApp {

    private static StudentDAO studentDAO = new StudentDAOImpl();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("=============================================");
        System.out.println("       STUDENT MANAGEMENT SYSTEM             ");
        System.out.println("=============================================");

        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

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
                    searchStudent();
                    break;
                case 6:
                    running = false;
                    System.out.println("\nExiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }

    private static void showMenu() {
        System.out.println("\n---------- MENU ----------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Search Student by ID");
        System.out.println("6. Exit");
        System.out.println("--------------------------");
    }

    // ---- Add Student ----
    private static void addStudent() {
        System.out.println("\n>> Add New Student");

        String name = readString("Name   : ");
        String email = readString("Email  : ");
        String course = readString("Course : ");
        int age = readInt("Age    : ");

        if (age < 1 || age > 120) {
            System.out.println("Invalid age! Must be between 1 and 120.");
            return;
        }

        Student student = new Student(name, email, course, age);

        if (studentDAO.addStudent(student)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Failed to add student.");
        }
    }

    // ---- View All ----
    private static void viewAllStudents() {
        System.out.println("\n>> All Students");

        List<Student> list = studentDAO.getAllStudents();

        if (list.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        printHeader();
        for (Student s : list) {
            System.out.println(s);
        }
        printLine();

        System.out.println("Total: " + list.size());
    }

    // ---- Update ----
    private static void updateStudent() {
        System.out.println("\n>> Update Student");

        int id = readInt("Enter Student ID to update: ");

        Student existing = studentDAO.getStudentById(id);
        if (existing == null) {
            System.out.println("Student not found with ID: " + id);
            return;
        }

        // show current info
        System.out.println("Current details:");
        printHeader();
        System.out.println(existing);
        printLine();

        System.out.println("Enter new details (leave blank to keep current):");

        String name = readOptional("New Name   [" + existing.getName() + "]: ");
        String email = readOptional("New Email  [" + existing.getEmail() + "]: ");
        String course = readOptional("New Course [" + existing.getCourse() + "]: ");
        String ageInput = readOptional("New Age    [" + existing.getAge() + "]: ");

        if (!name.isEmpty()) existing.setName(name);
        if (!email.isEmpty()) existing.setEmail(email);
        if (!course.isEmpty()) existing.setCourse(course);

        if (!ageInput.isEmpty()) {
            try {
                int newAge = Integer.parseInt(ageInput);
                if (newAge >= 1 && newAge <= 120) {
                    existing.setAge(newAge);
                } else {
                    System.out.println("Invalid age, keeping old value.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Not a valid number, keeping old age.");
            }
        }

        if (studentDAO.updateStudent(existing)) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Failed to update student.");
        }
    }

    // ---- Delete ----
    private static void deleteStudent() {
        System.out.println("\n>> Delete Student");

        int id = readInt("Enter Student ID to delete: ");

        Student existing = studentDAO.getStudentById(id);
        if (existing == null) {
            System.out.println("Student not found with ID: " + id);
            return;
        }

        // show who is being deleted
        printHeader();
        System.out.println(existing);
        printLine();

        String confirm = readString("Are you sure? (yes/no): ");
        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println("Cancelled.");
            return;
        }

        if (studentDAO.deleteStudent(id)) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Failed to delete student.");
        }
    }

    // ---- Search by ID ----
    private static void searchStudent() {
        System.out.println("\n>> Search Student");

        int id = readInt("Enter Student ID: ");
        Student student = studentDAO.getStudentById(id);

        if (student != null) {
            printHeader();
            System.out.println(student);
            printLine();
        } else {
            System.out.println("No student found with ID: " + id);
        }
    }

    // ---------- helper methods for input ----------

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int val = sc.nextInt();
                sc.nextLine(); // consume newline
                return val;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
            }
        }
    }

    private static String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    // for update fields - allows empty input (means keep old value)
    private static String readOptional(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    // ---------- table formatting ----------

    private static void printHeader() {
        printLine();
        System.out.printf("| %-5s | %-20s | %-25s | %-20s | %-4s |%n",
                "ID", "NAME", "EMAIL", "COURSE", "AGE");
        printLine();
    }

    private static void printLine() {
        System.out.println("+-------+----------------------+---------------------------+----------------------+------+");
    }
}
