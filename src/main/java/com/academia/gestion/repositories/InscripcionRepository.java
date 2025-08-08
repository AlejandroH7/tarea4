package com.academia.gestion.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.academia.gestion.entities.Inscripcion;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {
}