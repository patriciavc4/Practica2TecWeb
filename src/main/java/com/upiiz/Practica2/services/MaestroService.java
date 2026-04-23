package com.upiiz.Practica2.services;

import com.upiiz.Practica2.entities.MaestroEntity;

import java.util.List;
import java.util.Optional;

public interface MaestroService {
    MaestroEntity guardarMaestro(MaestroEntity maestro);
    List<MaestroEntity> listarMaestros();
    public Optional<MaestroEntity> actualizarMaestro(Long id, MaestroEntity maestroEntity);
    void eliminarMaestro(Long idMaestro);
    public Optional<MaestroEntity> getMaestroPorId(Long idMaestro);
}
