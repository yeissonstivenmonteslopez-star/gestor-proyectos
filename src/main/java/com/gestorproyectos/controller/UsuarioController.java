package com.gestorproyectos.controller;

import com.gestorproyectos.dao.UsuarioDAO;
import com.gestorproyectos.model.Usuario;
import com.gestorproyectos.model.RolUsuario;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final UsuarioDAO dao;

    public UsuarioController(UsuarioDAO dao) { this.dao = dao; }

    @GetMapping
    public List<Usuario> listar() { return dao.listar(); }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Usuario u) {
        // validaciones básicas
        if (u.getNombre() == null || u.getApellidos() == null || u.getCorreo() == null || u.getTelefono() == null || u.getRol()==null) {
            return ResponseEntity.badRequest().body("Todos los campos son obligatorios");
        }
        // validar rol
        try {
            RolUsuario.valueOf(u.getRol().name());
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body("Rol inválido");
        }
        Usuario creado = dao.crear(u);
        return ResponseEntity.ok(creado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable @NonNull Long id) {
        return dao.buscarPorId(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
