package com.example.colegio.service;

import com.example.colegio.model.Usuario;
import com.example.colegio.model.Alumno;
import com.example.colegio.model.Docente;
import com.example.colegio.repository.UsuarioRepository;
import com.example.colegio.repository.AlumnoRepository;
import com.example.colegio.repository.DocenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private AlumnoRepository alumnoRepository;

    @Autowired
    private DocenteRepository docenteRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // login: retorna Usuario si coincide email+password, si no null
    public Usuario login(String email, String contrasena) {
        Optional<Usuario> opt = usuarioRepository.findByEmail(email);
        if (opt.isPresent()) {
            Usuario u = opt.get();
            if (passwordEncoder.matches(contrasena, u.getContrasena())) {
                return u;
            }
        }
        return null;
    }

    // registro general
    public Usuario registrarUsuario(String email, String contrasena, Usuario.Rol rol) {
        if (usuarioRepository.findByEmail(email).isPresent()) {
            return null; // ya existe
        }
        Usuario u = new Usuario();
        u.setEmail(email);
        u.setContrasena(passwordEncoder.encode(contrasena));
        u.setRol(rol);
        Usuario saved = usuarioRepository.save(u);
        return saved;
    }

    // crear alumno vinculado a usuario
    public Alumno crearAlumno(String nombre, String apellido, String grado, Usuario usuario) {
        Alumno a = new Alumno();
        a.setNombre(nombre);
        a.setApellido(apellido);
        a.setGrado(grado);
        a.setUsuario(usuario);
        return alumnoRepository.save(a);
    }

    // crear docente vinculado a usuario
    public Docente crearDocente(String nombre, String apellido, String especialidad, Usuario usuario) {
        Docente d = new Docente();
        d.setNombre(nombre);
        d.setApellido(apellido);
        d.setEspecialidad(especialidad);
        d.setUsuario(usuario);
        return docenteRepository.save(d);
    }
}

