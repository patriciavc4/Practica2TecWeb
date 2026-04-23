package com.upiiz.Practica2.services;

import com.upiiz.Practica2.entities.MateriaEntity;
import com.upiiz.Practica2.repositories.MateriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MateriaServiceImpl implements MateriaService {

    @Autowired
    private MateriaRepository materiaRepository;

    @Override
    public MateriaEntity guardarMateria(MateriaEntity materia) {
        return materiaRepository.save(materia);
    }

    @Override
    public List<MateriaEntity> listarMaterias() {
        return materiaRepository.findAll();
    }

    @Override
    public Optional<MateriaEntity> actualizarMateria(Long id, MateriaEntity materiaEntity) {
        Optional<MateriaEntity> materiaActualizar = getMateriaPorId(id);
        if (materiaActualizar.isPresent()) {
            MateriaEntity materiaActual = materiaActualizar.get();
            materiaActual.setNombreMateria(materiaEntity.getNombreMateria());
            materiaActual.setSemestre(materiaEntity.getSemestre());
            materiaActual.setIdMaestro(materiaEntity.getIdMaestro());
            materiaRepository.save(materiaActual);
            return Optional.of(materiaActual);
        }
        return Optional.empty();
    }

    @Override
    public void eliminarMateria(Long id) {
        if (materiaRepository.existsById(id)) {
            materiaRepository.deleteById(id);
        }
    }

    @Override
    public Optional<MateriaEntity> getMateriaPorId(Long id) {
        return materiaRepository.findById(id);
    }
}