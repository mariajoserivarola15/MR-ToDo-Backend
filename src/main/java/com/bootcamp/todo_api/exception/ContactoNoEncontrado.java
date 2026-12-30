package com.bootcamp.todo_api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ContactoNoEncontrado extends RuntimeException {
    public ContactoNoEncontrado(Long id) {
        super("No se encontró el contacto con id " + id);
    }
}
