package utn.frc.backend.tpi.pruebas.domain.dto;

import java.time.LocalDateTime;

public class PruebaDTO {

    private Long idPrueba;
    private Long idVehiculo;
    private Long idInteresado;
    private Long idEmpleado;
    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
    private String comentarios;

    // Constructor por defecto
    public PruebaDTO() {}

    // Constructor con parámetros
    public PruebaDTO(Long idPrueba, Long idVehiculo, Long idInteresado, Long idEmpleado, LocalDateTime fechaHoraInicio, LocalDateTime fechaHoraFin, String comentarios) {
        this.idPrueba = idPrueba;
        this.idVehiculo = idVehiculo;
        this.idInteresado = idInteresado;
        this.idEmpleado = idEmpleado;
        this.fechaHoraInicio = fechaHoraInicio;
        this.fechaHoraFin = fechaHoraFin;
        this.comentarios = comentarios;
    }

    // Getters y Setters
    public Long getIdPrueba() {
        return idPrueba;
    }

    public void setIdPrueba(Long idPrueba) {
        this.idPrueba = idPrueba;
    }

    public Long getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(Long idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public Long getIdInteresado() {
        return idInteresado;
    }

    public void setIdInteresado(Long idInteresado) {
        this.idInteresado = idInteresado;
    }

    public Long getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public LocalDateTime getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public LocalDateTime getFechaHoraFin() {
        return fechaHoraFin;
    }

    public void setFechaHoraFin(LocalDateTime fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }

    // Método toString
    @Override
    public String toString() {
        return "PruebaDTO{" +
                "idPrueba=" + idPrueba +
                ", idVehiculo=" + idVehiculo +
                ", idInteresado=" + idInteresado +
                ", idEmpleado=" + idEmpleado +
                ", fechaHoraInicio=" + fechaHoraInicio +
                ", fechaHoraFin=" + fechaHoraFin +
                ", comentarios='" + comentarios + '\'' +
                '}';
    }
}
