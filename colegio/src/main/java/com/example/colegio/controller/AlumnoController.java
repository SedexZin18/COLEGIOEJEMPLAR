package com.example.colegio.controller;

import com.example.colegio.model.Alumno;
import com.example.colegio.model.Usuario;
import com.example.colegio.service.AlumnoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AlumnoController {

    @Autowired
    private AlumnoService alumnoService;

    // Página principal del alumno
    @GetMapping("/alumno")
    public String alumnoInicio(Model model, HttpSession session) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

        if (usuario == null) {
            return "redirect:/login";
        }

        Alumno alumno = alumnoService.buscarPorEmail(usuario.getEmail());
        model.addAttribute("alumno", alumno);

        // ✅ Ruta corregida
        return "sesiones/alumno";
    }

    // Página de perfil
    @GetMapping("/perfil")
    public String verPerfil(Model model, HttpSession session) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

        if (usuario == null) {
            return "redirect:/login";
        }

        Alumno alumno = alumnoService.buscarPorEmail(usuario.getEmail());
        model.addAttribute("alumno", alumno);

        // ✅ Ruta corregida
        return "sesiones/perfil";
    }
}
