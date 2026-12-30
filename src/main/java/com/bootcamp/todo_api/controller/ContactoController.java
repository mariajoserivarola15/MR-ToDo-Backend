package com.bootcamp.todo_api.controller;

import com.bootcamp.todo_api.model.Contacto;
import com.bootcamp.todo_api.model.ContactoNuevo;
import com.bootcamp.todo_api.service.ContactoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contactos")

public class ContactoController {
    private final ContactoService contactoService;

    public ContactoController(ContactoService contactoService) {
        this.contactoService = contactoService;
    }

    @GetMapping
    public List<Contacto> listar() {
        return contactoService.listar();
    }

    @GetMapping("/{id}")
    public Contacto ver(@PathVariable Long id) {
        return contactoService.ver(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Contacto crear(@Valid @RequestBody ContactoNuevo nuevo) {
        return contactoService.crear(nuevo);
    }

}
