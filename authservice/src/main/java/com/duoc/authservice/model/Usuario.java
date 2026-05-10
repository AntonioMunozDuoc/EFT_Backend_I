package com.duoc.authservice.model;

import jakarta.persistence.*;
import lombok.*;

// Entidad JPA para representar un usuario en la base de datos
@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String correo;
    private String contrasena;
    private String rol;
}