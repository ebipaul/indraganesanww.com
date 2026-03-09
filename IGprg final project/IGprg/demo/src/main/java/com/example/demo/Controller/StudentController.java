package com.example.demo.Controller;

import com.example.demo.Entity.Student;
import com.example.demo.Service.StudentService;
import com.example.demo.Repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private StudentService studentService;

    // ADD STUDENT (POSTMAN)
    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {

        Student savedStudent = studentRepository.save(student);

        return ResponseEntity.ok(savedStudent);
    }


    // LOGIN STUDENT
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Student student) {

        Optional<Student> studentData =
                studentService.findByRegisterNumberAndDateOfBirth(
                        student.getRegisterNumber(),
                        student.getDateOfBirth()
                );

        if (studentData.isPresent()) {
            return ResponseEntity.ok(studentData.get());
        } else {
            return ResponseEntity
                    .badRequest()
                    .body("Invalid Register Number or Date Of Birth");
        }
    }


    // GET STUDENT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudent(@PathVariable Long id) {

        Optional<Student> student = studentService.getStudentById(id);

        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        } else {
            return ResponseEntity
                    .badRequest()
                    .body("Student not found");
        }
    }

}