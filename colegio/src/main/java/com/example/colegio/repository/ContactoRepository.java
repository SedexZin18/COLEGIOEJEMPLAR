package com.example.colegio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.colegio.model.Contacto;

public interface ContactoRepository extends JpaRepository<Contacto, Long> {
}
