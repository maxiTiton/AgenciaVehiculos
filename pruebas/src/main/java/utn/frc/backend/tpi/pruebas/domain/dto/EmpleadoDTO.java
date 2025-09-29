package utn.frc.backend.tpi.pruebas.domain.dto;

import java.util.List;

public class EmpleadoDTO {

    private Long idEmpleado;
    private String nombreEmpleado;
    private String apellidoEmpleado;
    private String telefonoEmpleado;
    private List<Long> pruebasIds;

    // Constructor vacío
    public EmpleadoDTO() {
    }

    // Constructor con todos los parámetros
    public EmpleadoDTO(Long idEmpleado, String nombreEmpleado, String apellidoEmpleado, String telefonoEmpleado, List<Long> pruebasIds) {
        this.idEmpleado = idEmpleado;
        this.nombreEmpleado = nombreEmpleado;
        this.apellidoEmpleado = apellidoEmpleado;
        this.telefonoEmpleado = telefonoEmpleado;
        this.pruebasIds = pruebasIds;
    }

    // Getter y setter para idEmpleado
    public Long getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    // Getter y setter para nombreEmpleado
    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }

    // Getter y setter para apellidoEmpleado
    public String getApellidoEmpleado() {
        return apellidoEmpleado;
    }

    public void setApellidoEmpleado(String apellidoEmpleado) {
        this.apellidoEmpleado = apellidoEmpleado;
    }

    // Getter y setter para telefonoEmpleado
    public String getTelefonoEmpleado() {
        return telefonoEmpleado;
    }

    public void setTelefonoEmpleado(String telefonoEmpleado) {
        this.telefonoEmpleado = telefonoEmpleado;
    }

    // Getter y setter para pruebasIds
    public List<Long> getPruebasIds() {
        return pruebasIds;
    }

    public void setPruebasIds(List<Long> pruebasIds) {
        this.pruebasIds = pruebasIds;
    }
}

