package com.gestorproyectos.dao;

import com.gestorproyectos.model.Proyecto;
import com.gestorproyectos.model.Trazabilidad;
import com.gestorproyectos.repository.TrazabilidadRepository;
import org.springframework.lang.NonNull;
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
        // Registrar fecha actual
        t.setFecha(LocalDateTime.now());

        // Guardar la trazabilidad generada
        Trazabilidad saved = repo.save(t);

        // Actualizar el estado del proyecto vinculado
        Proyecto proyecto = t.getProyecto();
        proyecto.setEstadoActual(t.getNuevoEstado());
        proyectoDAO.guardar(proyecto);

        return saved;
    }

    public List<Trazabilidad> historialPorProyecto(@NonNull Long idProyecto) {
        return repo.findByProyectoIdProyectoOrderByFechaDesc(idProyecto);
    }
}
