package com.example.academia.controller;

import com.example.academia.model.Student;
import com.example.academia.service.StudentService;
import com.example.academia.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;
    private final CourseService courseService;

    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping
    public List<Student> getStudents() { return studentService.listStudents(); }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student s) { return ResponseEntity.ok(studentService.createStudent(s)); }

    @GetMapping("/{studentId}/courses")
    public ResponseEntity<?> getCoursesForStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(courseService.getCoursesForStudent(studentId));
    }
}
