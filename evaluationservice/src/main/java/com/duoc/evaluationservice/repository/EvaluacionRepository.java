package com.duoc.evaluationservice.repository;

import com.duoc.evaluationservice.model.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

//  Repositorio JPA para la entidad Evaluación, con métodos personalizados
public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long> {

    List<Evaluacion> findByCursoId(Long cursoId);
}