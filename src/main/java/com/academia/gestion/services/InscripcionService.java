package com.academia.gestion.services;

import com.academia.gestion.entities.Inscripcion;
import com.academia.gestion.repositories.InscripcionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InscripcionService {

    @Autowired
    private InscripcionRepository inscripcionRepository;

    public Inscripcion createInscripcion(Inscripcion inscripcion) {
        return inscripcionRepository.save(inscripcion);
    }

    public List<Inscripcion> getAllInscripciones() {
        return inscripcionRepository.findAll();
    }

    public Optional<Inscripcion> getInscripcionById(Long id) {
        return inscripcionRepository.findById(id);
    }

    public Inscripcion updateInscripcion(Long id, Inscripcion inscripcion) {
        if (inscripcionRepository.existsById(id)) {
            return inscripcionRepository.save(inscripcion);
        }
        return null;
    }

    public void deleteInscripcion(Long id) {
        inscripcionRepository.deleteById(id);
    }
}