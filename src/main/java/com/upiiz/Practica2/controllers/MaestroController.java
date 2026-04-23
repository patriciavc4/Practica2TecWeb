package com.upiiz.Practica2.controllers;

import com.upiiz.Practica2.entities.MaestroEntity;
import com.upiiz.Practica2.services.MaestroServiceImpl;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/maestros")
public class MaestroController {

    @Autowired
    private MaestroServiceImpl maestroServiceImpl;

    @GetMapping
    public String maestros(HttpSession session, Model model) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        List<MaestroEntity> listadoMaestros = maestroServiceImpl.listarMaestros();
        model.addAttribute("maestros", listadoMaestros);
        return "listado-maestros";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioAgregar(HttpSession session, Model model) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        model.addAttribute("maestro", new MaestroEntity());
        return "agregar-maestro";
    }

    @PostMapping
    public String agregarMaestro(HttpSession session, @ModelAttribute MaestroEntity maestroEntity) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        maestroServiceImpl.guardarMaestro(maestroEntity);
        return "redirect:/maestros";
    }

    @GetMapping("/actualizar/{id}")
    public String mostrarFormularioActualizar(@PathVariable long id, HttpSession session, Model model) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        Optional<MaestroEntity> maestro = maestroServiceImpl.getMaestroPorId(id);
        if (maestro.isPresent()) {
            model.addAttribute("maestro", maestro.get());
            return "actualizar-maestro";
        }
        return "redirect:/maestros";
    }

    @PostMapping("/actualizar")
    public String actualizarMaestro(HttpSession session, @ModelAttribute MaestroEntity maestroEntity) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        maestroServiceImpl.actualizarMaestro(maestroEntity.getIdMaestro(), maestroEntity);
        return "redirect:/maestros";
    }

    @GetMapping("/eliminar/{id}")
    public String mostrarConfirmacionEliminacion(@PathVariable long id, HttpSession session, Model model) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        Optional<MaestroEntity> maestro = maestroServiceImpl.getMaestroPorId(id);
        if (maestro.isPresent()) {
            model.addAttribute("maestro", maestro.get());
            return "eliminar-maestro";
        }
        return "redirect:/maestros";
    }

    @PostMapping("/eliminar")
    public String eliminarMaestro(HttpSession session, @ModelAttribute MaestroEntity maestroEntity) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        maestroServiceImpl.eliminarMaestro(maestroEntity.getIdMaestro());
        return "redirect:/maestros";
    }
}