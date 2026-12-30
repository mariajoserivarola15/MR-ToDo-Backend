package com.bootcamp.todo_api.repository;

import com.bootcamp.todo_api.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByStatusIgnoreCase(String status);
    List<Tarea> findByTextContainingIgnoreCase(String text);
    List<Tarea> findByStatusIgnoreCaseAndTextContainingIgnoreCase(String status, String text);
    long countByStatusIgnoreCase(String status);
    boolean existsByText(String text);
}
