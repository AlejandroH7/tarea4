package com.academia.gestion.services;

import com.academia.gestion.entities.Profesor;
import com.academia.gestion.repositories.ProfesorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesorService {

    @Autowired
    private ProfesorRepository profesorRepository;

    public Profesor createProfesor(Profesor profesor) {
        return profesorRepository.save(profesor);
    }

    public List<Profesor> getAllProfesores() {
        return profesorRepository.findAll();
    }

    public Optional<Profesor> getProfesorById(Long id) {
        return profesorRepository.findById(id);
    }

    public Profesor updateProfesor(Long id, Profesor profesor) {
        if (profesorRepository.existsById(id)) {
            return profesorRepository.save(profesor);
        }
        return null;
    }

    public void deleteProfesor(Long id) {
        profesorRepository.deleteById(id);
    }
}