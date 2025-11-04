package com.example.academia.service;

import com.example.academia.model.Student;
import java.util.List;

public interface StudentService {
    List<Student> listStudents();
    Student createStudent(Student s);
}
