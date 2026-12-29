package com.bootcamp.todo_api.model;

public record Tarea (
    Long id,
    String text,
    String priority,
    String date,
    String status
){}
