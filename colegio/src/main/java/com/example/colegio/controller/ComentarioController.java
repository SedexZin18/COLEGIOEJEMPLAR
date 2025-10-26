package com.example.colegio.controller;

import com.example.colegio.model.Comentario;
import com.example.colegio.repository.ComentarioRepository;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/comentarios")
@CrossOrigin(origins = "*") // permite que JS en tu HTML acceda
public class ComentarioController {

    private final ComentarioRepository repo;

    public ComentarioController(ComentarioRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Comentario> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Object guardar(@Valid @RequestBody Comentario comentario, BindingResult result) {
        if (result.hasErrors()) {
            List<String> errores = result.getFieldErrors()
                    .stream()
                    .map(error -> error.getDefaultMessage())
                    .collect(Collectors.toList());
            return errores;
        }
        return repo.save(comentario);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
