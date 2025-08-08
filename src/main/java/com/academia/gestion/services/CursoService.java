package com.academia.gestion.services;



import com.academia.gestion.entities.Curso;
import com.academia.gestion.repositories.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public Curso createCurso(Curso curso) {
        return cursoRepository.save(curso);
    }

    public List<Curso> getAllCursos() {
        return cursoRepository.findAll();
    }

    public Optional<Curso> getCursoById(Long id) {
        return cursoRepository.findById(id);
    }

    public Curso updateCurso(Long id, Curso curso) {
        if (cursoRepository.existsById(id)) {
            return cursoRepository.save(curso);
        }
        return null;
    }

    public void deleteCurso(Long id) {
        cursoRepository.deleteById(id);
    }
}