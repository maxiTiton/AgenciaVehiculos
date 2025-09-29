package utn.frc.backend.tpi.pruebas.domain.dto;

public class PosicionDTO {
    private Long idPosicion;
    private Long idVehiculo;
    private String fechaHora;
    private Integer latitud;
    private Integer longitud;

    // Constructor por defecto
    public PosicionDTO() {}

    // Constructor completo
    public PosicionDTO(Long idPosicion, Long idVehiculo, String fechaHora, Integer latitud, Integer longitud) {
        this.idPosicion = idPosicion;
        this.idVehiculo = idVehiculo;
        this.fechaHora = fechaHora;
        this.latitud = latitud;
        this.longitud = longitud;
    }

    // Getters y Setters
    public Long getIdPosicion() {
        return idPosicion;
    }

    public void setIdPosicion(Long idPosicion) {
        this.idPosicion = idPosicion;
    }

    public Long getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(Long idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public Integer getLatitud() {
        return latitud;
    }

    public void setLatitud(Integer latitud) {
        this.latitud = latitud;
    }

    public Integer getLongitud() {
        return longitud;
    }

    public void setLongitud(Integer longitud) {
        this.longitud = longitud;
    }

    // Método toString
    @Override
    public String toString() {
        return "PosicionDTO{" +
                "idPosicion=" + idPosicion +
                ", idVehiculo=" + idVehiculo +
                ", fechaHora='" + fechaHora + '\'' +
                ", latitud=" + latitud +
                ", longitud=" + longitud +
                '}';
    }
}
