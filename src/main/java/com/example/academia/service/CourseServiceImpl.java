package com.example.academia.service;

import com.example.academia.model.*;
import com.example.academia.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Set;

@Service
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepo;
    private final ProfessorRepository profRepo;
    private final StudentRepository studentRepo;

    public CourseServiceImpl(CourseRepository courseRepo, ProfessorRepository profRepo, StudentRepository studentRepo) {
        this.courseRepo = courseRepo;
        this.profRepo = profRepo;
        this.studentRepo = studentRepo;
    }

    public List<Course> listCourses() { return courseRepo.findAll(); }
    public List<Professor> listProfessors() { return profRepo.findAll(); }
    public List<Student> listStudents() { return studentRepo.findAll(); }

    @Transactional
    public Course createCourse(String nombre, String descripcion, Long professorId) {
        Professor prof = profRepo.findById(professorId)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
        Course c = new Course(nombre, descripcion, prof);
        return courseRepo.save(c);
    }

    @Transactional
    public Course assignStudentToCourse(Long courseId, Long studentId) {
        Course course = courseRepo.findById(courseId).orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        Student student = studentRepo.findById(studentId).orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
        Set<Student> students = course.getStudents();
        if (students == null) {
            students = new java.util.HashSet<>();
            course.setStudents(students);
        }
        students.add(student);
        return courseRepo.save(course);
    }

    public List<Course> getCoursesForStudent(Long studentId) {
        Student s = studentRepo.findById(studentId).orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
        return new java.util.ArrayList<>(s.getCourses());
    }
}
