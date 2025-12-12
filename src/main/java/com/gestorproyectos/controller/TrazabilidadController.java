package com.gestorproyectos.controller;

import com.gestorproyectos.dao.TrazabilidadDAO;
import com.gestorproyectos.dao.ProyectoDAO;
import com.gestorproyectos.dao.UsuarioDAO;
import com.gestorproyectos.model.Trazabilidad;
import com.gestorproyectos.model.Proyecto;
import com.gestorproyectos.model.Usuario;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/trazabilidad")
public class TrazabilidadController {
    private final TrazabilidadDAO trazDAO;
    private final ProyectoDAO proyectoDAO;
    private final UsuarioDAO usuarioDAO;

    public TrazabilidadController(TrazabilidadDAO trazDAO, ProyectoDAO proyectoDAO, UsuarioDAO usuarioDAO) {
        this.trazDAO = trazDAO;
        this.proyectoDAO = proyectoDAO;
        this.usuarioDAO = usuarioDAO;
    }

    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody Trazabilidad t) {
        if (t.getProyecto()==null || t.getProyecto().getIdProyecto()==null || t.getUsuarioQueRealiza()==null || t.getUsuarioQueRealiza().getIdUsuario()==null || t.getNuevoEstado()==null) {
            return ResponseEntity.badRequest().body("Proyecto (id), usuarioQueRealiza (id) y nuevoEstado son obligatorios");
        }
        Proyecto p = proyectoDAO.buscarPorId(Objects.requireNonNull(t.getProyecto().getIdProyecto())).orElse(null);
        if (p==null) return ResponseEntity.badRequest().body("Proyecto no existe");
        Usuario u = usuarioDAO.buscarPorId(Objects.requireNonNull(t.getUsuarioQueRealiza().getIdUsuario())).orElse(null);
        if (u==null) return ResponseEntity.badRequest().body("Usuario que realiza no existe");

        t.setProyecto(p);
        t.setUsuarioQueRealiza(u);
        Trazabilidad creado = trazDAO.registrar(t);
        return ResponseEntity.ok(creado);
    }

    @GetMapping("/proyecto/{id}")
    public ResponseEntity<List<com.gestorproyectos.model.Trazabilidad>> historial(@PathVariable Long id) {
        return ResponseEntity.ok(trazDAO.historialPorProyecto(Objects.requireNonNull(id)));
    }
}
