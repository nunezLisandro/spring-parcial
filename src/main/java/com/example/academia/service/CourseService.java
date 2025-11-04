package com.example.academia.service;

import com.example.academia.model.Course;
import com.example.academia.model.Professor;
import com.example.academia.model.Student;
import java.util.List;

public interface CourseService {
    List<Course> listCourses();
    Course createCourse(String nombre, String descripcion, Long professorId);
    Course assignStudentToCourse(Long courseId, Long studentId);
    List<Course> getCoursesForStudent(Long studentId);
    List<Professor> listProfessors();
    List<Student> listStudents();
}
