package com.duoc.authservice.repository;

import com.duoc.authservice.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

// Repositorio JPA para la entidad Usuario, proporciona métodos CRUD básicos
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}