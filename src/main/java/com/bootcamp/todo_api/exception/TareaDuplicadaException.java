package com.bootcamp.todo_api.exception;

public class TareaDuplicadaException extends RuntimeException {

    public TareaDuplicadaException() {
        super("Ya existe una tarea con ese texto");
    }
}
