-- first create the database manually:
-- CREATE DATABASE student_management_db;

-- then connect to it and run the below queries

-- creating students table
CREATE TABLE IF NOT EXISTS students (
    id      SERIAL          PRIMARY KEY,
    name    VARCHAR(100)    NOT NULL,
    email   VARCHAR(100)    NOT NULL UNIQUE,
    course  VARCHAR(100)    NOT NULL,
    age     INT             NOT NULL
);

-- some sample data
INSERT INTO students (name, email, course, age) VALUES
    ('Rahul Sharma',   'rahul.sharma@email.com',   'Computer Science', 21),
    ('Priya Patel',    'priya.patel@email.com',     'Mathematics',      22),
    ('Amit Kumar',     'amit.kumar@email.com',      'Physics',          20),
    ('Sneha Reddy',    'sneha.reddy@email.com',     'Chemistry',        23),
    ('Vikram Singh',   'vikram.singh@email.com',    'Electronics',      21);
