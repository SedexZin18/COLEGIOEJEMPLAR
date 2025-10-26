package com.example.colegio.controller;

import com.example.colegio.model.Usuario;
import com.example.colegio.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    // Mostrar formulario de login
    @GetMapping({"/", "/login"})
    public String loginForm() {
        return "sesiones/login";
    }

    // Procesar login
    @PostMapping("/login")
    public String procesarLogin(@RequestParam String email,
                                @RequestParam String contrasena,
                                Model model,
                                HttpSession session) {

        if (!email.endsWith("@colegio.ejemplar")) {
            model.addAttribute("error", "Debe usar correo institucional (@colegio.ejemplar)");
            return "sesiones/login";
        }

        Usuario u = authService.login(email, contrasena);
        if (u == null) {
            model.addAttribute("error", "Correo o contraseña incorrectos");
            return "sesiones/login";
        }

        // guardar usuario en sesión
        session.setAttribute("usuarioLogueado", u);

        if (u.getRol() == Usuario.Rol.ALUMNO) {
            return "redirect:/alumno";
        } else {
            return "redirect:/docente";
        }
    }

    // Mostrar formulario de registro
    @GetMapping("/registro")
    public String registroForm(Model model) {
        model.addAttribute("roles", Usuario.Rol.values());
        return "sesiones/registro";
    }

    // Procesar registro
    @PostMapping("/registro")
    public String procesarRegistro(@RequestParam String email,
                                   @RequestParam String contrasena,
                                   @RequestParam String rol,
                                   @RequestParam(required=false) String nombre,
                                   @RequestParam(required=false) String apellido,
                                   @RequestParam(required=false) String grado,
                                   @RequestParam(required=false) String especialidad,
                                   Model model,
                                   HttpSession session) {

        if (!email.endsWith("@colegio.ejemplar")) {
            model.addAttribute("error", "El correo debe terminar en @colegio.ejemplar");
            model.addAttribute("roles", Usuario.Rol.values());
            return "sesiones/registro";
        }

        Usuario.Rol usuarioRol;
        try {
            usuarioRol = Usuario.Rol.valueOf(rol);
        } catch (Exception ex) {
            model.addAttribute("error", "Rol inválido");
            model.addAttribute("roles", Usuario.Rol.values());
            return "sesiones/registro";
        }

        Usuario nuevo = authService.registrarUsuario(email, contrasena, usuarioRol);
        if (nuevo == null) {
            model.addAttribute("error", "Ya existe un usuario con ese correo");
            model.addAttribute("roles", Usuario.Rol.values());
            return "sesiones/registro";
        }

        // crear perfil (alumno o docente)
        if (usuarioRol == Usuario.Rol.ALUMNO) {
            authService.crearAlumno(
                nombre != null ? nombre : "SinNombre",
                apellido != null ? apellido : "SinApellido",
                grado != null ? grado : "SinGrado",
                nuevo
            );
        } else {
            authService.crearDocente(
                nombre != null ? nombre : "SinNombre",
                apellido != null ? apellido : "SinApellido",
                especialidad != null ? especialidad : "General",
                nuevo
            );
        }

        // iniciar sesión automáticamente
        session.setAttribute("usuarioLogueado", nuevo);
        if (usuarioRol == Usuario.Rol.ALUMNO) return "redirect:/alumno";
        else return "redirect:/docente";
    }

    // Cerrar sesión
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
