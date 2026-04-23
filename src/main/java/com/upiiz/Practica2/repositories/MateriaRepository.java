package com.upiiz.Practica2.repositories;

import com.upiiz.Practica2.entities.MateriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MateriaRepository extends JpaRepository<MateriaEntity, Long> {

    long countBySemestre(int semestre);
}
