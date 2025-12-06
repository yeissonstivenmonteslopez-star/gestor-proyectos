package com.gestorproyectos.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "trazabilidad")
public class Trazabilidad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTrazabilidad;

    @ManyToOne
    @JoinColumn(name = "id_proyecto")
    private Proyecto proyecto;

    @Column(columnDefinition = "TEXT")
    private String observacion;

    @ManyToOne
    @JoinColumn(name = "usuario_que_realiza")
    private Usuario usuarioQueRealiza;

    private LocalDateTime fecha;

    @Enumerated(EnumType.STRING)
    private EstadoProyecto nuevoEstado;

    public Trazabilidad() {}

    // getters y setters
    public Long getIdTrazabilidad() { return idTrazabilidad; }
    public void setIdTrazabilidad(Long idTrazabilidad) { this.idTrazabilidad = idTrazabilidad; }
    public Proyecto getProyecto() { return proyecto; }
    public void setProyecto(Proyecto proyecto) { this.proyecto = proyecto; }
    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }
    public Usuario getUsuarioQueRealiza() { return usuarioQueRealiza; }
    public void setUsuarioQueRealiza(Usuario usuarioQueRealiza) { this.usuarioQueRealiza = usuarioQueRealiza; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public EstadoProyecto getNuevoEstado() { return nuevoEstado; }
    public void setNuevoEstado(EstadoProyecto nuevoEstado) { this.nuevoEstado = nuevoEstado; }
}
