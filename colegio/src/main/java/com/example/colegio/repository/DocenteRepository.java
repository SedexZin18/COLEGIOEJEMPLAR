package com.example.colegio.repository;

import com.example.colegio.model.Docente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocenteRepository extends JpaRepository<Docente, Long> {
    Docente findByUsuarioEmail(String email);
}

