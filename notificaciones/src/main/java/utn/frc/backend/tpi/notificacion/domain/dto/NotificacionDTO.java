package utn.frc.backend.tpi.notificacion.domain.dto;

import utn.frc.backend.tpi.pruebas.domain.dto.InteresadoDTO;

public class NotificacionDTO {
    private Long id;
    private String mensaje;
    private InteresadoDTO interesado;  // Se cambia para usar InteresadoDTO

    // Constructor sin parámetros
    public NotificacionDTO() {}

    // Constructor con parámetros
    public NotificacionDTO(Long id, String mensaje, InteresadoDTO interesado) {
        this.id = id;
        this.mensaje = mensaje;
        this.interesado = interesado;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public InteresadoDTO getInteresado() {
        return interesado;
    }

    public void setInteresado(InteresadoDTO interesado) {
        this.interesado = interesado;
    }

    // Métodos equals y hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NotificacionDTO that = (NotificacionDTO) o;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return 31;
    }

    // Método toString
    @Override
    public String toString() {
        return "NotificacionDTO{" +
                "id=" + id +
                ", mensaje='" + mensaje + '\'' +
                ", interesado=" + interesado +
                '}';
    }
}


