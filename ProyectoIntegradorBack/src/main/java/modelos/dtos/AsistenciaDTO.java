package modelos.dtos;

import ayudas.EstadosAsistencia;
import java.time.LocalDate;

public class AsistenciaDTO {
    private Integer id;
    private LocalDate fecha;
    private String observacion;
    private EstadosAsistencia estado;

    public AsistenciaDTO() {
    }

    public AsistenciaDTO(Integer id, LocalDate fecha, String observacion, EstadosAsistencia estado) {
        this.id = id;
        this.fecha = fecha;
        this.observacion = observacion;
        this.estado = estado;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public EstadosAsistencia getEstado() {
        return estado;
    }

    public void setEstado(EstadosAsistencia estado) {
        this.estado = estado;
    }
}
