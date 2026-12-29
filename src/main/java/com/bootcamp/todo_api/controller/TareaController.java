package com.bootcamp.todo_api.controller;

import com.bootcamp.todo_api.model.Tarea;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tareas") // Todas las rutas de este controlador empiezan con /tareas.
public class TareaController {

    // LinkedHashMap conserva el orden de creación y usa el id como clave.
    private final Map<Long, Tarea> tareas = new LinkedHashMap<>();

    // Devuelve todas las tareas guardadas en memoria.
    @GetMapping
    public List<Tarea> listar() {
        return new ArrayList<>(tareas.values());
    }

    // Convierte el JSON recibido en una Tarea y responde con estado 201 Created.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tarea crear(@RequestBody Tarea tarea) {
        tareas.put(tarea.id(), tarea);
        return tarea;
    }

    // Busca una tarea por su id; si no existe, responde 404 Not Found.
    @GetMapping("/{id}")
    public ResponseEntity<Tarea> ver(@PathVariable Long id) {
        Tarea tarea = tareas.get(id);
        return tarea == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(tarea);
    }

    // Elimina la tarea si existe y responde siempre 204 No Content.
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar(@PathVariable Long id) {
        tareas.remove(id);
    }

    // Actualiza solo los campos enviados; los que llegan como null se conservan.
    @PatchMapping("/{id}")
    public ResponseEntity<Tarea> actualizar(
            @PathVariable Long id,
            @RequestBody Tarea cambios
    ) {
        Tarea tareaActual = tareas.get(id);
        if (tareaActual == null) {
            return ResponseEntity.notFound().build();
        }

        Tarea tareaActualizada = new Tarea(
                id,
                cambios.text() != null ? cambios.text() : tareaActual.text(),
                cambios.priority() != null ? cambios.priority() : tareaActual.priority(),
                cambios.date() != null ? cambios.date() : tareaActual.date(),
                cambios.status() != null ? cambios.status() : tareaActual.status()
        );
        tareas.put(id, tareaActualizada);
        return ResponseEntity.ok(tareaActualizada);
    }
}
