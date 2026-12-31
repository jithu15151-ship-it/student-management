package student_management.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import student_management.entity.Student;
import student_management.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

//Constructor injection
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

//display all students
    @GetMapping
    public List<Student> getAllStudent() {
        return studentService.getAllStudent();
    }

//get student by id
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return studentService.getStudentById(id);
    }

    //add student
    @PostMapping
    public ResponseEntity<String> addStudent(@RequestBody Student student) {
        boolean result = studentService.addStudent(student);
        if (result) {
            return ResponseEntity.status(HttpStatus.CREATED).body("student created successfully");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Student must be 18 years old");
    }

    //delete student
    @DeleteMapping("/{id}")
    public boolean deleteStudent(@PathVariable int id) {
        return studentService.deleteStudent(id);

    }

//update student
    @PutMapping("/{id}")
    public boolean updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {
        return studentService.updateStudent(id, updatedStudent);
    }

}
