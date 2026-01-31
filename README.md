# Student Management System

A simple console-based Java application to manage student records. Built using Core Java, JDBC, and PostgreSQL.

## What it does

- Add a new student
- View all students
- Update student details
- Delete a student
- Search student by ID

All operations work through a menu in the terminal.

## Tech Stack

- Java (JDK 8+)
- JDBC for database connection
- PostgreSQL as the database
- PostgreSQL JDBC Driver

## Project Structure

```
src/
├── model/
│   └── Student.java          -- student class (fields, getters, setters)
├── dao/
│   ├── StudentDAO.java       -- interface for DB operations
│   └── StudentDAOImpl.java   -- actual JDBC queries
├── util/
│   └── DBConnection.java     -- handles DB connection
└── main/
    └── MainApp.java          -- main class with menu
sql/
└── schema.sql                -- table creation + sample data
```

## Database Setup

1. Make sure PostgreSQL is installed and running
2. Open psql or pgAdmin and create the database:

```sql
CREATE DATABASE student_management_db;
```

3. Connect to the database and run `sql/schema.sql`
4. Open `src/util/DBConnection.java` and set your PostgreSQL username and password

## How to Run

1. Download the PostgreSQL JDBC driver from https://jdbc.postgresql.org/download/
2. Open terminal in the `src` folder

**Compile:**
```
javac -cp ".;path/to/postgresql.jar" model/Student.java dao/StudentDAO.java dao/StudentDAOImpl.java util/DBConnection.java main/MainApp.java
```

**Run:**
```
java -cp ".;path/to/postgresql.jar" main.MainApp
```

Replace `path/to/postgresql.jar` with the actual location of the jar file on your system.

## Sample Output

```
=============================================
       STUDENT MANAGEMENT SYSTEM
=============================================

---------- MENU ----------
1. Add Student
2. View All Students
3. Update Student
4. Delete Student
5. Search Student by ID
6. Exit
--------------------------
Enter your choice: 2

>> All Students
+-------+----------------------+---------------------------+----------------------+------+
| ID    | NAME                 | EMAIL                     | COURSE               | AGE  |
+-------+----------------------+---------------------------+----------------------+------+
| 1     | Rahul Sharma         | rahul.sharma@email.com    | Computer Science     | 21   |
| 2     | Priya Patel          | priya.patel@email.com     | Mathematics          | 22   |
| 3     | Amit Kumar           | amit.kumar@email.com      | Physics              | 20   |
+-------+----------------------+---------------------------+----------------------+------+
Total: 3
```

## Things I learned while building this

- How JDBC connects Java to a database
- Why PreparedStatement is better than Statement (prevents SQL injection)
- How the DAO pattern separates database code from the rest of the app
- try-with-resources for auto-closing connections
- Handling bad user input with InputMismatchException
