package com.example.academia.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String email;
    private String apellido;
    private String telefono;

    // Si se necesita más adelante, la colección de cursos se puede añadir
    // pero por ahora mantenemos la relación unidireccional desde Course -> Professor

    // 🔹 Constructor vacío
    public Professor() {}

    // 🔹 Constructor con parámetros
    public Professor(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }

    public Professor(String nombre, String apellido, String email, String telefono) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
    }

    // 🔹 Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    // No exponemos colección de cursos para evitar bidireccionalidad
}
