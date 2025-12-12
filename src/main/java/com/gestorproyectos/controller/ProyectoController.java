package com.gestorproyectos.controller;

import com.gestorproyectos.dao.ProyectoDAO;
import com.gestorproyectos.model.Proyecto;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
public class ProyectoController {
    private final ProyectoDAO proyectoDAO;

    public ProyectoController(ProyectoDAO proyectoDAO) {
        this.proyectoDAO = proyectoDAO;
    }

    @GetMapping
    public List<Proyecto> listar() { return proyectoDAO.listar(); }

   

    @GetMapping("/{id}")
    public ResponseEntity<?> detalle(@PathVariable @NonNull Long id) {
        return proyectoDAO.buscarPorId(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
