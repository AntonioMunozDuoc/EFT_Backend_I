package com.duoc.courseservice.service;

import com.duoc.courseservice.model.Curso;
import com.duoc.courseservice.repository.CursoRepository;
import com.duoc.courseservice.exception.RecursoNoEncontradoException;
import org.springframework.stereotype.Service;

import java.util.List;

// Servicio encargado de la lógica de negocio relacionada con la entidad Curso.
@Service
public class CursoService {

    private final CursoRepository repo;

    public CursoService(CursoRepository repo) {
        this.repo = repo;
    }

    public List<Curso> getAll() {
        return repo.findAll();
    }

    public Curso getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Curso no encontrado con id: " + id));
    }

    public Curso save(Curso c) {

        if (c.getNombre() == null || c.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del curso es obligatorio");
        }

        if (c.getDescripcion() == null || c.getDescripcion().trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción del curso es obligatoria");
        }

        return repo.save(c);
    }

    public Curso update(Long id, Curso c) {

        Curso existente = getById(id);

        existente.setNombre(
                (c.getNombre() != null && !c.getNombre().trim().isEmpty())
                        ? c.getNombre()
                        : existente.getNombre()
        );

        existente.setDescripcion(
                (c.getDescripcion() != null && !c.getDescripcion().trim().isEmpty())
                        ? c.getDescripcion()
                        : existente.getDescripcion()
        );

        return repo.save(existente);
    }

    public void delete(Long id) {
        Curso existente = getById(id);
        repo.delete(existente);
    }
}