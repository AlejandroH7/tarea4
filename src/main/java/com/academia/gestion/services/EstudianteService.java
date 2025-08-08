package com.academia.gestion.services;


import com.academia.gestion.entities.Estudiante;
import com.academia.gestion.repositories.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    public Estudiante createEstudiante(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    public List<Estudiante> getAllEstudiantes() {
        return estudianteRepository.findAll();
    }

    public Optional<Estudiante> getEstudianteById(Long id) {
        return estudianteRepository.findById(id);
    }

    public Estudiante updateEstudiante(Long id, Estudiante estudiante) {
        if (estudianteRepository.existsById(id)) {
            return estudianteRepository.save(estudiante);
        }
        return null;
    }

    public void deleteEstudiante(Long id) {
        estudianteRepository.deleteById(id);
    }
}