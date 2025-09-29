package utn.frc.backend.tpi.pruebas.domain.dto;


import java.util.Objects;

public class ErrorDTO {
    private String mensaje;
    public ErrorDTO(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ErrorDTO errorDTO = (ErrorDTO) o;
        return Objects.equals(mensaje, errorDTO.mensaje);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(mensaje);
    }

    @Override
    public String toString() {
        return "ErrorDTO{" +
                "mensaje='" + mensaje + '\'' +
                '}';
    }
}
