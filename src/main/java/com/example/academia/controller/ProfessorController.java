package com.example.academia.controller;

import com.example.academia.model.Professor;
import com.example.academia.service.ProfessorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/professors")
public class ProfessorController {

    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    @GetMapping
    public List<Professor> getProfessors() { return professorService.listProfessors(); }

    @PostMapping
    public ResponseEntity<Professor> createProfessor(@RequestBody Professor p) { return ResponseEntity.ok(professorService.createProfessor(p)); }
}
