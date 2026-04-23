package com.upiiz.Practica2.services;

import com.upiiz.Practica2.entities.MateriaEntity;

import java.util.List;
import java.util.Optional;

public interface MateriaService {
    MateriaEntity guardarMateria(MateriaEntity materia);
    List<MateriaEntity> listarMaterias();
    public Optional<MateriaEntity> actualizarMateria(Long id, MateriaEntity materiaEntity);
    void eliminarMateria(Long idMateria);
    public Optional<MateriaEntity> getMateriaPorId(Long idMateria);
}
