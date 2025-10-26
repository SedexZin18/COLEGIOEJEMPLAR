package com.example.colegio.initializer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.colegio.model.Usuario;
import com.example.colegio.repository.UsuarioRepository;
import com.example.colegio.service.AuthService;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private AuthService authService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public void run(String... args) throws Exception {
        // Solo insertar si no existe
        if (usuarioRepository.findByEmail("juan@colegio.ejemplar").isEmpty()) {
            Usuario u1 = authService.registrarUsuario("juan@colegio.ejemplar", "1234", Usuario.Rol.ALUMNO);
            authService.crearAlumno("Juan", "Pérez", "5°A", u1);
        }
        

        if (usuarioRepository.findByEmail("maria@colegio.ejemplar").isEmpty()) {
            Usuario u2 = authService.registrarUsuario("maria@colegio.ejemplar", "1234", Usuario.Rol.DOCENTE);
            authService.crearDocente("María", "Gómez", "Matemática", u2);
        }
    }
}

