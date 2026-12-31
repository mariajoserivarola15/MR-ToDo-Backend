package com.bootcamp.todo_api.controller;

import com.bootcamp.todo_api.model.ResumenTareas;
import com.bootcamp.todo_api.model.Tarea;
import com.bootcamp.todo_api.model.TareaNueva;
import com.bootcamp.todo_api.service.TareaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/tareas") // Todas las rutas de este controlador empiezan con /tareas.

public class TareaController {

    private final TareaService tareaService;

    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    @GetMapping
    public List<Tarea> listar(
            @RequestParam(required = false) Boolean hecha,
            @RequestParam(required = false) String q
    ) {
        return tareaService.listar(hecha, q);
    }

    @GetMapping("/resumen")
    public ResumenTareas resumen() {
        return tareaService.resumen();
    }

    @GetMapping("/{id}")
    public Tarea ver(@PathVariable Long id) {
        return tareaService.ver(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tarea crear(@Valid @RequestBody TareaNueva nueva) {
        return tareaService.crear(nueva);
    }

    @PatchMapping("/{id}")
    public Tarea actualizar(
            @PathVariable Long id,
            @RequestBody Tarea cambios
    ) {
        return tareaService.actualizar(id, cambios);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar(@PathVariable Long id) {
        tareaService.borrar(id);
    }
}
