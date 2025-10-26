package com.example.colegio.controller;

import com.example.colegio.model.Contacto;
import com.example.colegio.repository.ContactoRepository;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/contactos")
@CrossOrigin(origins = "*")
public class ContactoController {

    private final ContactoRepository repo;

    public ContactoController(ContactoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Contacto> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Object guardar(@Valid @RequestBody Contacto contacto, BindingResult result) {
        if (result.hasErrors()) {
            List<String> errores = result.getFieldErrors()
                    .stream()
                    .map(error -> error.getDefaultMessage())
                    .collect(Collectors.toList());
            return errores;
        }
        return repo.save(contacto);
    }
}
