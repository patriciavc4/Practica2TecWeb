package com.upiiz.Practica2.controllers;

import com.upiiz.Practica2.entities.MaestroEntity;
import com.upiiz.Practica2.entities.MateriaEntity;
import com.upiiz.Practica2.repositories.UserRepository;
import com.upiiz.Practica2.services.MaestroServiceImpl;
import com.upiiz.Practica2.services.MateriaServiceImpl;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/estadisticas")
public class EstadisticasController {

    @Autowired
    private MaestroServiceImpl maestroService;

    @Autowired
    private MateriaServiceImpl materiaService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public String mostrarEstadisticas(HttpSession session, Model model) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }

        List<MaestroEntity> maestros = maestroService.listarMaestros();
        List<MateriaEntity> materias = materiaService.listarMaterias();

        long totalMaestros = maestros.size();
        long totalMaterias = materias.size();
        long totalUsuarios = userRepository.count();

        double promedio = (totalMaestros > 0) ? (double) totalMaterias / totalMaestros : 0;

        model.addAttribute("totalMaestros", totalMaestros);
        model.addAttribute("totalMaterias", totalMaterias);
        model.addAttribute("totalUsuarios", totalUsuarios);
        model.addAttribute("promedio", String.format("%.2f", promedio));

        return "estadisticas";
    }
}