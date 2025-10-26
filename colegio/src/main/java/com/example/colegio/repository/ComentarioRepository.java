package com.example.colegio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.colegio.model.Comentario;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
}
