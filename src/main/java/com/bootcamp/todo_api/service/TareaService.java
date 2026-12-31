package com.bootcamp.todo_api.service;

import com.bootcamp.todo_api.model.ResumenTareas;
import com.bootcamp.todo_api.exception.TareaDuplicadaException;
import com.bootcamp.todo_api.exception.TareaNoEncontrada;
import com.bootcamp.todo_api.model.Tarea;
import com.bootcamp.todo_api.model.TareaNueva;
import com.bootcamp.todo_api.repository.TareaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {

    private final TareaRepository repo;

    public TareaService(TareaRepository repo) {
        this.repo = repo;
    }

    public List<Tarea> listar(Boolean hecha, String q) {
        String texto = q == null || q.isBlank() ? null : q;
        String estado = hecha == null ? null : hecha ? "completed" : "pending";

        if (estado != null && texto != null) {
            return repo.findByStatusIgnoreCaseAndTextContainingIgnoreCase(estado, texto);
        }
        if (estado != null) {
            return repo.findByStatusIgnoreCase(estado);
        }
        if (texto != null) {
            return repo.findByTextContainingIgnoreCase(texto);
        }
        return repo.findAll();
    }

    public ResumenTareas resumen() {
        long hechas = repo.countByStatusIgnoreCase("completed");
        long pendientes = repo.countByStatusIgnoreCase("pending");
        return new ResumenTareas(repo.count(), hechas, pendientes);
    }

    public Tarea ver(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new TareaNoEncontrada(id));
    }

    public Tarea crear(TareaNueva nueva) {
        if (repo.existsByText(nueva.text())) {
            throw new TareaDuplicadaException();
        }

        Tarea tarea = new Tarea();
        tarea.setId(nueva.id());
        tarea.setText(nueva.text());
        tarea.setPriority(nueva.priority());
        tarea.setDate(nueva.date());
        tarea.setStatus(nueva.status());
        return repo.save(tarea);
    }

    public Tarea actualizar(Long id, Tarea cambios) {
        Tarea tarea = ver(id);

        if (cambios.getText() != null) {
            tarea.setText(cambios.getText());
        }
        if (cambios.getPriority() != null) {
            tarea.setPriority(cambios.getPriority());
        }
        if (cambios.getDate() != null) {
            tarea.setDate(cambios.getDate());
        }
        if (cambios.getStatus() != null) {
            tarea.setStatus(cambios.getStatus());
        }

        return repo.save(tarea);
    }

    public void borrar(Long id) {
        ver(id);
        repo.deleteById(id);
    }
}
