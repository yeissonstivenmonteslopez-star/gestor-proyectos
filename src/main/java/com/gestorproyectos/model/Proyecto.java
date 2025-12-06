package com.gestorproyectos.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "proyecto")
public class Proyecto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProyecto;

    private LocalDateTime fechaRadicacion;
    private String nombre;
    private String descripcion;

    @Enumerated(EnumType.STRING)
    private EstadoProyecto estadoActual;

    private LocalDateTime fechaUltimaActualizacion;

    @ManyToOne
    @JoinColumn(name = "id_gestor_asignado")
    private Usuario gestorAsignado;

    public Proyecto() {}

    // getters y setters
    public Long getIdProyecto() { return idProyecto; }
    public void setIdProyecto(Long idProyecto) { this.idProyecto = idProyecto; }
    public LocalDateTime getFechaRadicacion() { return fechaRadicacion; }
    public void setFechaRadicacion(LocalDateTime fechaRadicacion) { this.fechaRadicacion = fechaRadicacion; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public EstadoProyecto getEstadoActual() { return estadoActual; }
    public void setEstadoActual(EstadoProyecto estadoActual) { this.estadoActual = estadoActual; }
    public LocalDateTime getFechaUltimaActualizacion() { return fechaUltimaActualizacion; }
    public void setFechaUltimaActualizacion(LocalDateTime fechaUltimaActualizacion) { this.fechaUltimaActualizacion = fechaUltimaActualizacion; }
    public Usuario getGestorAsignado() { return gestorAsignado; }
    public void setGestorAsignado(Usuario gestorAsignado) { this.gestorAsignado = gestorAsignado; }
}
