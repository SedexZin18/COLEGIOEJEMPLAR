package com.example.colegio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.colegio.model.Docente;
import com.example.colegio.repository.DocenteRepository;

@Service
public class DocenteService {

    @Autowired
    private DocenteRepository docenteRepository;

    public Docente buscarPorEmail(String email) {
        return docenteRepository.findByUsuarioEmail(email);
    }
}
