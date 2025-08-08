package com.academia.gestion.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Profesor {
    @Id
    private Long id_profesor;
    private String nombre_completo;
    private String correo;

    // Getters y Setters
    public Long getId_profesor() {
        return id_profesor;
    }

    public void setId_profesor(Long id_profesor) {
        this.id_profesor = id_profesor;
    }

    public String getNombre_completo() {
        return nombre_completo;
    }

    public void setNombre_completo(String nombre_completo) {
        this.nombre_completo = nombre_completo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}
