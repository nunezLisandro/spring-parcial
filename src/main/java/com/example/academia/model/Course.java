package com.example.academia.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonBackReference;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    // 🔹 Relación con el profesor
    @ManyToOne
    @JoinColumn(name = "professor_id")
    @JsonBackReference // evita bucle cuando el profesor tiene cursos
    private Professor professor;

    // 🔹 Relación con los estudiantes
    @ManyToMany
    @JoinTable(
            name = "course_student",
            joinColumns = @JoinColumn(name = "course_id"),
            inverseJoinColumns = @JoinColumn(name = "student_id")
    )
    @JsonManagedReference // permite mostrar los estudiantes sin recursión infinita
    private Set<Student> students = new HashSet<>();

    // 🔹 Constructor vacío requerido por JPA
    public Course() {}

    // 🔹 Constructor que usa tu servicio
    public Course(String nombre, Professor professor) {
        this.nombre = nombre;
        this.professor = professor;
    }

    // 🔹 Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Professor getProfessor() { return professor; }
    public void setProfessor(Professor professor) { this.professor = professor; }

    public Set<Student> getStudents() { return students; }
    public void setStudents(Set<Student> students) { this.students = students; }
}
