-- ============================================================
-- Student Management System - Database Schema (PostgreSQL)
-- ============================================================
-- Run this script in PostgreSQL to set up the required database
-- and table before running the Java application.
-- ============================================================

-- Step 1: Create the database
-- Run this command separately in psql or pgAdmin:
-- CREATE DATABASE student_management_db;

-- Step 2: Connect to the database
-- In psql:  \c student_management_db
-- In pgAdmin: select student_management_db from the sidebar

-- Step 3: Create the students table
CREATE TABLE IF NOT EXISTS students (
    id      SERIAL          PRIMARY KEY,
    name    VARCHAR(100)    NOT NULL,
    email   VARCHAR(100)    NOT NULL UNIQUE,
    course  VARCHAR(100)    NOT NULL,
    age     INT             NOT NULL
);

-- Step 4: (Optional) Insert sample data for testing
INSERT INTO students (name, email, course, age) VALUES
    ('Rahul Sharma',   'rahul.sharma@email.com',   'Computer Science', 21),
    ('Priya Patel',    'priya.patel@email.com',     'Mathematics',      22),
    ('Amit Kumar',     'amit.kumar@email.com',      'Physics',          20),
    ('Sneha Reddy',    'sneha.reddy@email.com',     'Chemistry',        23),
    ('Vikram Singh',   'vikram.singh@email.com',    'Electronics',      21);
