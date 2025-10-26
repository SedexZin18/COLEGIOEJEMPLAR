package com.example.colegio.repository;


import com.example.colegio.model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
    Alumno findByUsuarioEmail(String email);
}
