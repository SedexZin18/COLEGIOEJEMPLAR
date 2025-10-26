package com.example.colegio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Comentario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    private String nombre;

    @NotBlank(message = "El texto no puede estar vacío")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String texto;

    private LocalDateTime fecha = LocalDateTime.now();
}
