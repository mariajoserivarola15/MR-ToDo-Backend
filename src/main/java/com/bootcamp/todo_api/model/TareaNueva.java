package com.bootcamp.todo_api.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TareaNueva(
        @NotNull Long id,
        @NotBlank @Size(max = 100) String text,
        String priority,
        String date,
        String status
) {
}
