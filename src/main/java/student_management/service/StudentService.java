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
            studentRepository.save(student);
            return true;
        }
        return false;
    }

    public List<Student> getAllStudent() {
        return studentRepository.findAll();
    }

    public void deleteStudent(int id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return;
        }
    }

    public Student getStudentById(int id) {
        return studentRepository.findById(id).orElse(null);
    }

    public boolean updateStudent(int id,Student updatedStudent) {
        if(!studentRepository.existsById(id)){
            return false;
        }
        Student existingStudent = getStudentById(id);
        existingStudent.setName(updatedStudent.getName());
        existingStudent.setAge(updatedStudent.getAge());
        existingStudent.setCourse(updatedStudent.getCourse());
        existingStudent.setEmail(updatedStudent.getEmail());
        studentRepository.save(existingStudent);
        return true;
    }
}
