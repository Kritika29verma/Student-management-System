package dao;

import model.Student;
import java.util.List;

// interface for student database operations
// any class that implements this has to provide the actual logic

public interface StudentDAO {

    boolean addStudent(Student student);

    List<Student> getAllStudents();

    Student getStudentById(int id);

    boolean updateStudent(Student student);

    boolean deleteStudent(int id);
}
