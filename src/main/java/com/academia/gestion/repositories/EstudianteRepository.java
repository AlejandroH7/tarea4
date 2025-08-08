package com.academia.gestion.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.academia.gestion.entities.Estudiante;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
}