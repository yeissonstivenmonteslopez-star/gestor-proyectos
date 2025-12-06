package com.gestorproyectos.controller;

import com.gestorproyectos.dao.ProyectoDAO;
import com.gestorproyectos.dao.UsuarioDAO;
import com.gestorproyectos.model.Proyecto;
import com.gestorproyectos.model.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
public class ProyectoController {
    private final ProyectoDAO proyectoDAO;
    private final UsuarioDAO usuarioDAO;

    public ProyectoController(ProyectoDAO proyectoDAO, UsuarioDAO usuarioDAO) {
        this.proyectoDAO = proyectoDAO;
        this.usuarioDAO = usuarioDAO;
    }

    @GetMapping
    public List<Proyecto> listar() { return proyectoDAO.listar(); }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Proyecto p) {
        if (p.getNombre() == null || p.getDescripcion() == null || p.getGestorAsignado() == null || p.getGestorAsignado().getIdUsuario() == null) {
            return ResponseEntity.badRequest().body("Nombre, descripción y gestor asignado (idUsuario) son obligatorios");
        }
        Long idGestor = p.getGestorAsignado().getIdUsuario();
        Usuario gestor = usuarioDAO.buscarPorId(idGestor).orElse(null);
        if (gestor == null) return ResponseEntity.badRequest().body("El gestor asignado no existe");
        // inicializar estado si no viene
        if (p.getEstadoActual()==null) p.setEstadoActual(com.gestorproyectos.model.EstadoProyecto.RADICADO);
        Proyecto creado = proyectoDAO.crear(p, gestor);
        return ResponseEntity.ok(creado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> detalle(@PathVariable Long id) {
        return proyectoDAO.buscarPorId(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
