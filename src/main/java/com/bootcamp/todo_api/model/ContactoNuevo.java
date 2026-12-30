package com.bootcamp.todo_api.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ContactoNuevo(
    @NotNull Long id,
    @NotBlank String nombre,
    @NotBlank @Email String email) {}
