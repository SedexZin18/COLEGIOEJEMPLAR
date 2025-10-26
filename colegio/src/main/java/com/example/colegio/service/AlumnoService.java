package com.example.colegio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.colegio.model.Alumno;
import com.example.colegio.repository.AlumnoRepository;

@Service
public class AlumnoService {

    @Autowired
    private AlumnoRepository alumnoRepository;

    public Alumno buscarPorEmail(String email) {
        return alumnoRepository.findByUsuarioEmail(email);
    }
}

