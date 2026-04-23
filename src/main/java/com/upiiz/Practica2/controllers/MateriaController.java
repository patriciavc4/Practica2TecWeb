package com.upiiz.Practica2.controllers;

import com.upiiz.Practica2.entities.MateriaEntity;
import com.upiiz.Practica2.services.MaestroServiceImpl;
import com.upiiz.Practica2.services.MateriaServiceImpl;
import jakarta.servlet.http.HttpSession; // Importante
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/materias")
public class MateriaController {

    @Autowired
    private MateriaServiceImpl materiaServiceImpl;

    @Autowired
    private MaestroServiceImpl maestroServiceImpl;

    @GetMapping
    public String materias(HttpSession session, Model model) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        List<MateriaEntity> listadoMaterias = materiaServiceImpl.listarMaterias();
        model.addAttribute("materias", listadoMaterias);
        return "listado-materias";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioAgregar(HttpSession session, Model model) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        model.addAttribute("materia", new MateriaEntity());
        model.addAttribute("maestros", maestroServiceImpl.listarMaestros());
        return "agregar-materia";
    }

    @PostMapping
    public String agregarMateria(HttpSession session, @ModelAttribute MateriaEntity materiaEntity) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        materiaServiceImpl.guardarMateria(materiaEntity);
        return "redirect:/materias";
    }

    @GetMapping("/actualizar/{id}")
    public String mostrarFormularioActualizar(@PathVariable long id, HttpSession session, Model model) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        Optional<MateriaEntity> materia = materiaServiceImpl.getMateriaPorId(id);
        if (materia.isPresent()) {
            model.addAttribute("materia", materia.get());
            model.addAttribute("maestros", maestroServiceImpl.listarMaestros());
            return "actualizar-materia";
        }
        return "redirect:/materias";
    }

    @PostMapping("/actualizar")
    public String actualizarMateria(HttpSession session, @ModelAttribute MateriaEntity materiaEntity) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        materiaServiceImpl.actualizarMateria(materiaEntity.getIdMateria(), materiaEntity);
        return "redirect:/materias";
    }

    @GetMapping("/eliminar/{id}")
    public String mostrarConfirmacionEliminacion(@PathVariable long id, HttpSession session, Model model) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        Optional<MateriaEntity> materia = materiaServiceImpl.getMateriaPorId(id);
        if (materia.isPresent()) {
            model.addAttribute("materia", materia.get());
            model.addAttribute("maestros", maestroServiceImpl.listarMaestros());
            return "eliminar-materia";
        }
        return "redirect:/materias";
    }

    @PostMapping("/eliminar")
    public String eliminarMateria(HttpSession session, @ModelAttribute MateriaEntity materiaEntity) {
        if (session.getAttribute("usuario") == null) {
            return "redirect:/auth/login";
        }
        materiaServiceImpl.eliminarMateria(materiaEntity.getIdMateria());
        return "redirect:/materias";
    }
}