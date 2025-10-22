package com.example.academia.dto;

public class CreateCourseRequest {
    private String nombre;
    private Long professorId;
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Long getProfessorId() { return professorId; }
    public void setProfessorId(Long professorId) { this.professorId = professorId; }
}
