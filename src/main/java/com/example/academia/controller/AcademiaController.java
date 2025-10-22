package com.example.academia.controller;

import com.example.academia.dto.CreateCourseRequest;
import com.example.academia.model.*;
import com.example.academia.repository.*;
import com.example.academia.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/api")
public class AcademiaController {

    @Autowired
    private CourseService courseService;
    @Autowired
    private ProfessorRepository profRepo;
    @Autowired
    private StudentRepository studentRepo;

    // Professors
    @GetMapping("/professors")
    public List<Professor> getProfessors() { return courseService.listProfessors(); }

    @PostMapping("/professors")
    public Professor createProfessor(@RequestBody Professor p) { return profRepo.save(p); }

    // Students
    @GetMapping("/students")
    public List<Student> getStudents() { return courseService.listStudents(); }

    @PostMapping("/students")
    public Student createStudent(@RequestBody Student s) { return studentRepo.save(s); }

    // Courses
    @GetMapping("/courses")
    public List<Course> getCourses() { return courseService.listCourses(); }

    @PostMapping("/courses")
    public ResponseEntity<?> createCourse(@RequestBody CreateCourseRequest req) {
        // req contains nombre and professorId
        Course c = courseService.createCourse(req.getNombre(), req.getProfessorId());
        return ResponseEntity.ok(c);
    }

    @PostMapping("/courses/{courseId}/students/{studentId}")
    public ResponseEntity<?> assignStudent(@PathVariable Long courseId, @PathVariable Long studentId) {
        Course c = courseService.assignStudentToCourse(courseId, studentId);
        return ResponseEntity.ok(c);
    }

    @GetMapping("/students/{studentId}/courses")
    public ResponseEntity<?> getCoursesForStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(courseService.getCoursesForStudent(studentId));
    }
}
