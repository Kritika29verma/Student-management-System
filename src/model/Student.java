package model;

// This class represents a Student record from the database
// Each object = one row in the students table

public class Student {

    private int id;
    private String name;
    private String email;
    private String course;
    private int age;

    // default constructor
    public Student() {
    }

    // constructor without id (used while adding new student, id is auto-generated)
    public Student(String name, String email, String course, int age) {
        this.name = name;
        this.email = email;
        this.course = course;
        this.age = age;
    }

    // constructor with all fields (used when fetching from DB)
    public Student(int id, String name, String email, String course, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.age = age;
    }

    // getters and setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // to display student info in table format
    @Override
    public String toString() {
        return String.format("| %-5d | %-20s | %-25s | %-20s | %-4d |",
                id, name, email, course, age);
    }
}
