package com.upiiz.Practica2.entities;

import jakarta.persistence.*;

@Entity
@Table(name="materia")

public class MateriaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMateria;
    private String nombreMateria;
    private int semestre;
    private Long idMaestro;

    public MateriaEntity() {
    }

    public MateriaEntity(Long idMaestro, Long idMateria, String nombreMateria, int semestre) {
        this.idMaestro = idMaestro;
        this.idMateria = idMateria;
        this.nombreMateria = nombreMateria;
        this.semestre = semestre;
    }

    public Long getIdMaestro() {
        return idMaestro;
    }

    public void setIdMaestro(Long idMaestro) {
        this.idMaestro = idMaestro;
    }

    public Long getIdMateria() {
        return idMateria;
    }

    public void setIdMateria(Long idMateria) {
        this.idMateria = idMateria;
    }

    public String getNombreMateria() {
        return nombreMateria;
    }

    public void setNombreMateria(String nombreMateria) {
        this.nombreMateria = nombreMateria;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
}
