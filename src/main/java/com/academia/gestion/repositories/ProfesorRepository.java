package com.academia.gestion.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.academia.gestion.entities.Profesor;

public interface ProfesorRepository extends JpaRepository<Profesor, Long> {
}