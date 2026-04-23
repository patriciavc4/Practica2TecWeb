package com.upiiz.Practica2.services;

import com.upiiz.Practica2.entities.MaestroEntity;
import com.upiiz.Practica2.repositories.MaestroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MaestroServiceImpl implements MaestroService {

    @Autowired
    private MaestroRepository maestroRepository;

    @Override
    public MaestroEntity guardarMaestro(MaestroEntity maestro) {
        return maestroRepository.save(maestro);
    }

    @Override
    public List<MaestroEntity> listarMaestros() {
        return maestroRepository.findAll();
    }

    @Override
    public Optional<MaestroEntity> actualizarMaestro(Long id, MaestroEntity maestroEntity) {
        Optional<MaestroEntity> maestroActualizar = getMaestroPorId(id);
        if (maestroActualizar.isPresent()) {
            MaestroEntity maestroActual = maestroActualizar.get();
            maestroActual.setNombreMaestro(maestroEntity.getNombreMaestro());
            maestroActual.setEspecialidad(maestroEntity.getEspecialidad());
            maestroActual.setCorreo(maestroEntity.getCorreo());
            maestroRepository.save(maestroActual);
            return Optional.of(maestroActual);
        }
        return Optional.empty();
    }

    @Override
    public void eliminarMaestro(Long id) {
        if (maestroRepository.existsById(id)) {
            maestroRepository.deleteById(id);
        }
    }

    @Override
    public Optional<MaestroEntity> getMaestroPorId(Long id) {
        return maestroRepository.findById(id);
    }
}