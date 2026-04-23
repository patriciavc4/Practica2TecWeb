package com.upiiz.Practica2.entities;

import jakarta.persistence.*;

@Entity
@Table(name="maestro")
public class MaestroEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMaestro;
    private String nombreMaestro;
    private String especialidad;
    private String correo;

    public MaestroEntity() {
    }

    public MaestroEntity(String correo, String especialidad, Long idMaestro, String nombreMaestro) {
        this.correo = correo;
        this.especialidad = especialidad;
        this.idMaestro = idMaestro;
        this.nombreMaestro = nombreMaestro;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public Long getIdMaestro() {
        return idMaestro;
    }

    public void setIdMaestro(Long idMaestro) {
        this.idMaestro = idMaestro;
    }

    public String getNombreMaestro() {
        return nombreMaestro;
    }

    public void setNombreMaestro(String nombreMaestro) {
        this.nombreMaestro = nombreMaestro;
    }
}


