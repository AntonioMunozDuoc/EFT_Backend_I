package com.duoc.evaluationservice.service;

import com.duoc.evaluationservice.model.Evaluacion;
import com.duoc.evaluationservice.repository.EvaluacionRepository;
import com.duoc.evaluationservice.exception.RecursoNoEncontradoException;
import org.springframework.stereotype.Service;

import java.util.List;

//  Servicio para manejar la lógica de negocio relacionada con Evaluación
@Service
public class EvaluacionService {

    private final EvaluacionRepository repo;

    public EvaluacionService(EvaluacionRepository repo) {
        this.repo = repo;
    }

    public List<Evaluacion> getAll() {
        return repo.findAll();
    }

    public Evaluacion getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Evaluación no encontrada con id: " + id));
    }

    public Evaluacion save(Evaluacion e) {

        if (e.getNombre() == null || e.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la evaluación es obligatorio");
        }

        if (e.getPuntajeMaximo() <= 0) {
            throw new IllegalArgumentException("El puntaje debe ser mayor a 0");
        }

        return repo.save(e);
    }

    public Evaluacion update(Long id, Evaluacion e) {

        Evaluacion existente = getById(id);

        if (e.getNombre() != null && !e.getNombre().trim().isEmpty()) {
            existente.setNombre(e.getNombre());
        }

        existente.setCursoId(e.getCursoId());
        existente.setPuntajeMaximo(e.getPuntajeMaximo());
        existente.setFechaAplicacion(e.getFechaAplicacion());

        return repo.save(existente);
    }

    public void delete(Long id) {
        Evaluacion existente = getById(id);
        repo.delete(existente);
    }
}