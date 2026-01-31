# Student Management System

A clean, interview-ready Java console application that performs CRUD operations on student records using **Core Java + JDBC + PostgreSQL**.

---

## Project Overview

This is a menu-driven console application that allows users to:

- **Add** a new student
- **View** all students
- **Update** an existing student's details
- **Delete** a student (with confirmation)
- **Search** for a student by ID

The project demonstrates proper **OOP principles**, **DAO design pattern**, **JDBC with PreparedStatement**, and **clean separation of concerns**.

---

## Technologies Used

| Technology | Purpose                      |
|------------|------------------------------|
| Java (JDK) | Core programming language   |
| JDBC       | Database connectivity        |
| PostgreSQL | Relational database          |
| PostgreSQL JDBC Driver | JDBC driver for PostgreSQL |

---

## Project Structure

```
student-mngment-sys/
├── sql/
│   └── schema.sql              # SQL script to create database and table
├── src/
│   ├── model/
│   │   └── Student.java        # POJO / Model class (Encapsulation)
│   ├── dao/
│   │   ├── StudentDAO.java     # DAO Interface (Abstraction)
│   │   └── StudentDAOImpl.java # DAO Implementation (JDBC + SQL)
│   ├── util/
│   │   └── DBConnection.java   # Database connection utility
│   └── main/
│       └── MainApp.java        # Entry point with menu-driven UI
└── README.md
```

---

## How to Set Up the Database

### 1. Install PostgreSQL
Make sure PostgreSQL Server is installed and running on your machine.

### 2. Create the Database
Open **psql** (PostgreSQL command-line) or **pgAdmin** and run:

```sql
CREATE DATABASE student_management_db;
```

### 3. Run the SQL Script
Connect to the newly created database, then execute the schema script:

**Using psql:**
```bash
psql -U postgres -d student_management_db -f /path/to/student-mngment-sys/sql/schema.sql
```

**Using pgAdmin:**
Open the Query Tool on `student_management_db` and copy-paste the contents of `sql/schema.sql`.

### 4. Update Database Credentials
Open `src/util/DBConnection.java` and update these values to match your PostgreSQL setup:

```java
private static final String URL = "jdbc:postgresql://localhost:5432/student_management_db";
private static final String USERNAME = "postgres";   // your PostgreSQL username
private static final String PASSWORD = "postgres";   // your PostgreSQL password
```

---

## How to Run the Project

### Prerequisites
- **JDK 8 or higher** installed
- **PostgreSQL Server** installed and running
- **PostgreSQL JDBC Driver** JAR file downloaded
  - Download from: https://jdbc.postgresql.org/download/
  - Download the latest `postgresql-x.x.x.jar` file

### Step 1: Open a terminal / command prompt

Navigate to the project's `src` folder:

```cmd
cd "C:\Users\DELL\Desktop\project web\student-mngment-sys\src"
```

### Step 2: Compile all Java files

```cmd
javac -cp ".;C:\path\to\postgresql-x.x.x.jar" model\Student.java dao\StudentDAO.java dao\StudentDAOImpl.java util\DBConnection.java main\MainApp.java
```

Replace `C:\path\to\postgresql-x.x.x.jar` with the actual path to your PostgreSQL JDBC driver JAR file.

### Step 3: Run the application

```cmd
java -cp ".;C:\path\to\postgresql-x.x.x.jar" main.MainApp
```

---

## Sample Console Output

```
=====================================================
       STUDENT MANAGEMENT SYSTEM (Java + JDBC)
=====================================================

-----------------------------------------------------
                    MAIN MENU
-----------------------------------------------------
  1. Add Student
  2. View All Students
  3. Update Student
  4. Delete Student
  5. Search Student by ID
  6. Exit
-----------------------------------------------------
Enter your choice: 1

--- Add New Student ---
Enter Name   : Rahul Sharma
Enter Email  : rahul@email.com
Enter Course : Computer Science
Enter Age    : 21
[SUCCESS] Student added successfully!

-----------------------------------------------------
                    MAIN MENU
-----------------------------------------------------
  1. Add Student
  2. View All Students
  3. Update Student
  4. Delete Student
  5. Search Student by ID
  6. Exit
-----------------------------------------------------
Enter your choice: 2

--- All Students ---
+-------+----------------------+---------------------------+----------------------+------+
| ID    | NAME                 | EMAIL                     | COURSE               | AGE  |
+-------+----------------------+---------------------------+----------------------+------+
| 1     | Rahul Sharma         | rahul@email.com           | Computer Science     | 21   |
| 2     | Priya Patel          | priya@email.com           | Mathematics          | 22   |
+-------+----------------------+---------------------------+----------------------+------+
Total students: 2

-----------------------------------------------------
                    MAIN MENU
-----------------------------------------------------
  1. Add Student
  2. View All Students
  3. Update Student
  4. Delete Student
  5. Search Student by ID
  6. Exit
-----------------------------------------------------
Enter your choice: 5

--- Search Student by ID ---
Enter Student ID: 1
Student found:
+-------+----------------------+---------------------------+----------------------+------+
| ID    | NAME                 | EMAIL                     | COURSE               | AGE  |
+-------+----------------------+---------------------------+----------------------+------+
| 1     | Rahul Sharma         | rahul@email.com           | Computer Science     | 21   |
+-------+----------------------+---------------------------+----------------------+------+

-----------------------------------------------------
                    MAIN MENU
-----------------------------------------------------
  1. Add Student
  2. View All Students
  3. Update Student
  4. Delete Student
  5. Search Student by ID
  6. Exit
-----------------------------------------------------
Enter your choice: 6

Thank you for using Student Management System!
Goodbye!
```

---

## OOP Principles Demonstrated

| Principle       | Where Applied                                      |
|-----------------|----------------------------------------------------|
| Encapsulation   | `Student.java` - private fields with getters/setters |
| Abstraction     | `StudentDAO.java` - interface hiding implementation  |
| Polymorphism    | `StudentDAOImpl.java` implements `StudentDAO`        |
| Loose Coupling  | `MainApp.java` uses interface type `StudentDAO`      |

---

## Error Handling

- **SQL exceptions**: caught and displayed with descriptive messages in the DAO layer
- **Invalid user input**: handled using `InputMismatchException` and empty-string checks
- **Database connection failures**: caught in `DBConnection.java` with driver-not-found guidance
- **Age validation**: restricted to the range 1-150

---

## Key Interview Talking Points

1. **Why PreparedStatement instead of Statement?**
   - Prevents SQL injection attacks
   - Better performance for repeated queries (pre-compiled)

2. **Why use the DAO pattern?**
   - Separates database logic from business/UI logic
   - Makes it easy to switch databases without changing other layers

3. **Why try-with-resources?**
   - Automatically closes Connection, PreparedStatement, and ResultSet
   - Prevents resource leaks even if an exception occurs

4. **Why interface + implementation?**
   - Enables polymorphism and loose coupling
   - Makes testing easier (can create mock implementations)
