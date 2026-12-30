package com.bootcamp.todo_api.service;

import com.bootcamp.todo_api.exception.ContactoNoEncontrado;
import com.bootcamp.todo_api.model.ContactoNuevo;
import com.bootcamp.todo_api.repository.ContactoRepository;
import com.bootcamp.todo_api.model.Contacto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactoService {

    private final ContactoRepository repo;

    public ContactoService(ContactoRepository repo){
        this.repo = repo;
    }

    public List<Contacto> listar() {
        return repo.findAll();
    }

    public Contacto ver(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ContactoNoEncontrado(id));
    }

    public Contacto crear(ContactoNuevo nuevo){
        Contacto contacto = new Contacto();
        contacto.setId(nuevo.id());
        contacto.setNombre(nuevo.nombre());
        contacto.setEmail(nuevo.email());
        return repo.save(contacto);
    }

    public Contacto actualizar(Long id, Contacto cambios) {
        Contacto contacto = ver(id);

        if (cambios.getNombre() != null) {
            contacto.setNombre(cambios.getNombre());
        }
        if (cambios.getEmail() != null) {
            contacto.setEmail(cambios.getEmail());
        }

        return repo.save(contacto);
    }

    public void borrar(Long id) {
        ver(id);
        repo.deleteById(id);
    }
}
