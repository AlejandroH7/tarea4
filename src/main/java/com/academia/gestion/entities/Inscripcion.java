package com.academia.gestion.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Inscripcion {
    @Id
    private Long id_inscripcion;
    private Long carnet_estudiante;
    private Long id_curso;
    private Integer semestre;
    private Integer ciclo;
    private Double nota_final;
    private String fecha_evaluacion;

    // Getters y Setters
    public Long getId_inscripcion() {
        return id_inscripcion;
    }

    public void setId_inscripcion(Long id_inscripcion) {
        this.id_inscripcion = id_inscripcion;
    }

    public Long getCarnet_estudiante() {
        return carnet_estudiante;
    }

    public void setCarnet_estudiante(Long carnet_estudiante) {
        this.carnet_estudiante = carnet_estudiante;
    }

    public Long getId_curso() {
        return id_curso;
    }

    public void setId_curso(Long id_curso) {
        this.id_curso = id_curso;
    }

    public Integer getSemestre() {
        return semestre;
    }

    public void setSemestre(Integer semestre) {
        this.semestre = semestre;
    }

    public Integer getCiclo() {
        return ciclo;
    }

    public void setCiclo(Integer ciclo) {
        this.ciclo = ciclo;
    }

    public Double getNota_final() {
        return nota_final;
    }

    public void setNota_final(Double nota_final) {
        this.nota_final = nota_final;
    }

    public String getFecha_evaluacion() {
        return fecha_evaluacion;
    }

    public void setFecha_evaluacion(String fecha_evaluacion) {
        this.fecha_evaluacion = fecha_evaluacion;
    }
}
