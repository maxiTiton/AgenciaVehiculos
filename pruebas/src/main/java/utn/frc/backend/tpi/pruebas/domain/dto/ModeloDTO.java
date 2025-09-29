package utn.frc.backend.tpi.pruebas.domain.dto;

import java.util.List;

public class ModeloDTO {

    private Long idModelo;
    private Long idMarca;
    private String descripcion;
    private List<Long> idVehiculos;

    // Constructor por defecto
    public ModeloDTO() {}

    // Constructor completo
    public ModeloDTO(Long idModelo, Long idMarca, String descripcion, List<Long> idVehiculos) {
        this.idModelo = idModelo;
        this.idMarca = idMarca;
        this.descripcion = descripcion;
        this.idVehiculos = idVehiculos;
    }

    // Getters y Setters
    public Long getIdModelo() {
        return idModelo;
    }

    public void setIdModelo(Long idModelo) {
        this.idModelo = idModelo;
    }

    public Long getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(Long idMarca) {
        this.idMarca = idMarca;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<Long> getIdVehiculos() {
        return idVehiculos;
    }

    public void setIdVehiculos(List<Long> idVehiculos) {
        this.idVehiculos = idVehiculos;
    }

    // Método toString
    @Override
    public String toString() {
        return "ModeloDTO{" +
                "idModelo=" + idModelo +
                ", idMarca=" + idMarca +
                ", descripcion='" + descripcion + '\'' +
                ", idVehiculos=" + idVehiculos +
                '}';
    }
}
