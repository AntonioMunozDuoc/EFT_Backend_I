package com.duoc.authservice.service;

import com.duoc.authservice.model.Usuario;
import com.duoc.authservice.repository.UsuarioRepository;
import com.duoc.authservice.exception.RecursoNoEncontradoException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }

    public List<Usuario> getAll() {
        return repo.findAll();
    }

    public Usuario getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Usuario no encontrado con id: " + id));
    }

    public Usuario save(Usuario u) {

        if (u.getNombre() == null || u.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (u.getCorreo() == null || u.getCorreo().trim().isEmpty()) {
            throw new IllegalArgumentException("El correo es obligatorio");
        }

        return repo.save(u);
    }

    public Usuario update(Long id, Usuario u) {

        Usuario existente = getById(id);

        if (u.getNombre() != null && !u.getNombre().trim().isEmpty()) {
            existente.setNombre(u.getNombre());
        }

        if (u.getCorreo() != null && !u.getCorreo().trim().isEmpty()) {
            existente.setCorreo(u.getCorreo());
        }

        if (u.getContrasena() != null && !u.getContrasena().trim().isEmpty()) {
            existente.setContrasena(u.getContrasena());
        }

        if (u.getRol() != null) {
            existente.setRol(u.getRol());
        }

        return repo.save(existente);
    }

    public void delete(Long id) {
        Usuario existente = getById(id);
        repo.delete(existente);
    }
}