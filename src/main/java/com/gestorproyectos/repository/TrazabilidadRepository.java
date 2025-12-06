package com.gestorproyectos.repository;

import com.gestorproyectos.model.Trazabilidad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrazabilidadRepository extends JpaRepository<Trazabilidad, Long> {

    // Buscar la trazabilidad por proyecto
    List<Trazabilidad> findByProyectoIdProyecto(Long idProyecto);

    // Buscar la trazabilidad por proyecto ordenada por fecha descendente
    List<Trazabilidad> findByProyectoIdProyectoOrderByFechaDesc(Long idProyecto);

}
