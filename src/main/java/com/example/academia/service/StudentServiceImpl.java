package com.example.academia.service;

import com.example.academia.model.Student;
import com.example.academia.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepo;

    public StudentServiceImpl(StudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }

    public List<Student> listStudents() { return studentRepo.findAll(); }

    public Student createStudent(Student s) { return studentRepo.save(s); }
}
