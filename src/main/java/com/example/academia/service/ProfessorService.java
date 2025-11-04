package com.example.academia.service;

import com.example.academia.model.Professor;
import java.util.List;

public interface ProfessorService {
    List<Professor> listProfessors();
    Professor createProfessor(Professor p);
}
