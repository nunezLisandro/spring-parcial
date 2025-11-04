package com.example.academia.controller;

import com.example.academia.dto.CreateCourseRequest;
import com.example.academia.model.Course;
import com.example.academia.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getCourses() { return courseService.listCourses(); }

    @PostMapping
    public ResponseEntity<?> createCourse(@RequestBody CreateCourseRequest req) {
        Course c = courseService.createCourse(req.getNombre(), req.getDescripcion(), req.getProfessorId());
        return ResponseEntity.ok(c);
    }

    @PostMapping("/{courseId}/students/{studentId}")
    public ResponseEntity<?> assignStudent(@PathVariable Long courseId, @PathVariable Long studentId) {
        Course c = courseService.assignStudentToCourse(courseId, studentId);
        return ResponseEntity.ok(c);
    }
}
