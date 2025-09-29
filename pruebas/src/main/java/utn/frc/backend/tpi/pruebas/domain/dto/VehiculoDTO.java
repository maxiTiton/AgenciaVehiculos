package utn.frc.backend.tpi.pruebas.domain.dto;

import java.util.List;

public class VehiculoDTO {

    private Long idVehiculo;
    private String patente;
    private Long idModelo;
    private List<Long> idPruebas;
    private List<Long> idPosiciones;

    // Constructor por defecto
    public VehiculoDTO() {}

    // Constructor con parámetros
    public VehiculoDTO(Long idVehiculo, String patente, Long idModelo, List<Long> idPruebas, List<Long> idPosiciones) {
        this.idVehiculo = idVehiculo;
        this.patente = patente;
        this.idModelo = idModelo;
        this.idPruebas = idPruebas;
        this.idPosiciones = idPosiciones;
    }

    // Getters y Setters
    public Long getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(Long idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public Long getIdModelo() {
        return idModelo;
    }

    public void setIdModelo(Long idModelo) {
        this.idModelo = idModelo;
    }

    public List<Long> getIdPruebas() {
        return idPruebas;
    }

    public void setIdPruebas(List<Long> idPruebas) {
        this.idPruebas = idPruebas;
    }

    public List<Long> getIdPosiciones() {
        return idPosiciones;
    }

    public void setIdPosiciones(List<Long> idPosiciones) {
        this.idPosiciones = idPosiciones;
    }

    // Método toString
    @Override
    public String toString() {
        return "VehiculoDTO{" +
                "idVehiculo=" + idVehiculo +
                ", patente='" + patente + '\'' +
                ", idModelo=" + idModelo +
                ", idPruebas=" + idPruebas +
                ", idPosiciones=" + idPosiciones +
                '}';
    }
}
