package com.example.academia.service;

import com.example.academia.model.Professor;
import com.example.academia.repository.ProfessorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProfessorServiceImpl implements ProfessorService {
    private final ProfessorRepository profRepo;

    public ProfessorServiceImpl(ProfessorRepository profRepo) {
        this.profRepo = profRepo;
    }

    public List<Professor> listProfessors() { return profRepo.findAll(); }

    public Professor createProfessor(Professor p) { return profRepo.save(p); }
}
