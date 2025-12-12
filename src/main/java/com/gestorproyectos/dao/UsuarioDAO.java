package com.gestorproyectos.dao;

import com.gestorproyectos.model.Usuario;
import com.gestorproyectos.repository.UsuarioRepository;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UsuarioDAO {
    private final UsuarioRepository repo;

    public UsuarioDAO(UsuarioRepository repo) { this.repo = repo; }

    public @NonNull Usuario crear(@NonNull Usuario u) { return repo.save(u); }
    public @NonNull List<Usuario> listar() { return repo.findAll(); }
    public Optional<Usuario> buscarPorId(@NonNull Long id) { return repo.findById(id); }
    public Optional<Usuario> buscarPorCorreo(String correo) { return repo.findByCorreo(correo); }
    public @NonNull Usuario guardar(@NonNull Usuario u) { return repo.save(u); }
    public void eliminar(@NonNull Long id) { repo.deleteById(id); }
}

