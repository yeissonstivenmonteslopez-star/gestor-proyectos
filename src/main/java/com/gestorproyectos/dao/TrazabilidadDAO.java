package com.gestorproyectos.dao;

import com.gestorproyectos.model.Proyecto;
import com.gestorproyectos.model.Trazabilidad;
import com.gestorproyectos.repository.TrazabilidadRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class TrazabilidadDAO {
    private final TrazabilidadRepository repo;
    private final ProyectoDAO proyectoDAO;

    public TrazabilidadDAO(TrazabilidadRepository repo, ProyectoDAO proyectoDAO) {
        this.repo = repo;
        this.proyectoDAO = proyectoDAO;
    }

    @Transactional
    public Trazabilidad registrar(Trazabilidad t) {
        // registrar fecha
        t.setFecha(LocalDateTime.now());
        // guardar trazabilidad
        Trazabilidad saved = repo.save(t);
        // actualizar proyecto estado y fecha
        Proyecto p = t.getProyecto();
        p.setEstadoActual(t.getNuevoEstado());
        proyectoDAO.guardar(p);
        return saved;
    }

    public List<Trazabilidad> historialPorProyecto(Long idProyecto) {
        return repo.findByProyectoIdProyectoOrderByFechaDesc(idProyecto);
    
    }
    
}
