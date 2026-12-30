package com.bootcamp.todo_api.repository;

import com.bootcamp.todo_api.model.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactoRepository extends JpaRepository<Contacto, Long> {
}
