package com.bootcamp.todo_api.controller;


import com.bootcamp.todo_api.exception.TareaNoEncontrada;
import com.bootcamp.todo_api.exception.TareaDuplicadaException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice

public class ManejoErrores {
    @ExceptionHandler(TareaNoEncontrada.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> noEncontrada(TareaNoEncontrada e) {
        return Map.of("error", e.getMessage());
    }

    @ExceptionHandler(TareaDuplicadaException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> tareaDuplicada(TareaDuplicadaException e) {
        return Map.of("error", e.getMessage());
    }

    @ExceptionHandler(
            MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> invalido(
            MethodArgumentNotValidException e) {
        Map<String, String> errores =
                new HashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(f -> errores.put(
                        f.getField(), f.getDefaultMessage()));
        return errores;
    }
}
