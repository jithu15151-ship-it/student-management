package student_management.repository;

import org.springframework.stereotype.Repository;
import student_management.entity.Student;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {
    private List<Student> studentList = new ArrayList<>();

    public void addStudent(Student student) {
        studentList.add(student);
    }

    public List<Student> getAllStudent() {

        return studentList;
    }

    public Student getStudentById(int id) {

        for (Student s : studentList) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public Boolean updateStudent(int id, Student updatedStudent) {
        for (Student s : studentList) {
            if (s.getId() == id) {

                s.setName(updatedStudent.getName());
                s.setAge(updatedStudent.getAge());
                s.setCourse(updatedStudent.getCourse());

                s.setEmail(updatedStudent.getEmail());
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(int id) {
        Student std;
        std = getStudentById(id);
        return studentList.remove(std);


    }

}



