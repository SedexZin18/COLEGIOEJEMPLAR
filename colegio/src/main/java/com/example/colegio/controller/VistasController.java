package com.example.colegio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VistasController {

    @GetMapping("/contacto")
    public String contacto() {
        return "vistas/contacto"; // templates/vistas/contacto.html
    }

    @GetMapping("/noticias")
    public String noticias() {
        return "vistas/noticias"; // templates/vistas/noticias.html
    }

    @GetMapping("/talleres")
    public String talleres() {
        return "vistas/talleres"; // templates/vistas/talleres.html
    }
}

