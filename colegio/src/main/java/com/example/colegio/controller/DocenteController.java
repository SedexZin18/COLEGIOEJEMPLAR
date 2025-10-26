package com.example.colegio.controller;

import com.example.colegio.model.Docente;
import com.example.colegio.model.Usuario;
import com.example.colegio.service.DocenteService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DocenteController {

    @Autowired
    private DocenteService docenteService;

    // Página principal del docente (menú o dashboard)
    @GetMapping("/docente")
    public String docenteInicio(Model model, HttpSession session) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

        if (usuario == null) {
            return "redirect:/login";
        }

        Docente docente = docenteService.buscarPorEmail(usuario.getEmail());
        model.addAttribute("docente", docente);

        return "sesiones/docente"; // incluye la carpeta sesiones
    }

    // Página de perfil del docente
    @GetMapping("/perfil-docente")
    public String verPerfilDocente(Model model, HttpSession session) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogueado");

        if (usuario == null) {
            return "redirect:/login";
        }

        Docente docente = docenteService.buscarPorEmail(usuario.getEmail());
        model.addAttribute("docente", docente);

        return "sesiones/perfil-docente"; // incluye la carpeta sesiones
    }
}
