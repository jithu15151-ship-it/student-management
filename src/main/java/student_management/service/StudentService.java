package student_management.service;

import org.springframework.stereotype.Service;
import student_management.entity.Student;
import student_management.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public boolean addStudent(Student student) {
        if (student.getAge() >= 18) {
            studentRepository.addStudent(student);
            return true;
        }
        return false;
    }

    public List<Student> getAllStudent() {
        return studentRepository.getAllStudent();
    }

    public boolean updateStudent(int id, Student updatedStudent) {
        return studentRepository.updateStudent(id, updatedStudent);
    }

    public boolean deleteStudent(int id) {
        return studentRepository.deleteStudent(id);
    }

    public Student getStudentById(int id) {
        return studentRepository.getStudentById(id);
    }
}
