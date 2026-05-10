package com.duoc.evaluationservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

//  Entidad JPA que representa una evaluación en el sistema
@Entity
@Table(name = "evaluaciones")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Evaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long cursoId;
    private String nombre;
    private int puntajeMaximo;

    private LocalDate fechaAplicacion;
}