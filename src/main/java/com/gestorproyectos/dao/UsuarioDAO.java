package com.gestorproyectos.dao;

import com.gestorproyectos.model.Usuario;
import com.gestorproyectos.repository.UsuarioRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UsuarioDAO {
    private final UsuarioRepository repo;

    public UsuarioDAO(UsuarioRepository repo) { this.repo = repo; }

    public Usuario crear(Usuario u) { return repo.save(u); }
    public List<Usuario> listar() { return repo.findAll(); }
    public Optional<Usuario> buscarPorId(Long id) { return repo.findById(id); }
    public Optional<Usuario> buscarPorCorreo(String correo) { return repo.findByCorreo(correo); }
}
