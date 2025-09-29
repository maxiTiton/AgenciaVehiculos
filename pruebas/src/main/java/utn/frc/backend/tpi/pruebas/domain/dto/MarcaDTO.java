package utn.frc.backend.tpi.pruebas.domain.dto;

import java.util.List;
import java.util.Objects;

public class MarcaDTO {
    private Long idMarca;
    private String nombreMarca;
    private List<Long> idModelos;

    public MarcaDTO(){};

    public MarcaDTO(Long idMarca, String nombreMarca, List<Long> idModelos) {
        this.idMarca = idMarca;
        this.nombreMarca = nombreMarca;
        this.idModelos = idModelos;
    }

    public Long getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(Long idMarca) {
        this.idMarca = idMarca;
    }

    public String getNombreMarca() {
        return nombreMarca;
    }

    public void setNombreMarca(String nombreMarca) {
        this.nombreMarca = nombreMarca;
    }

    public List<Long> getIdModelos() {
        return idModelos;
    }

    public void setIdModelos(List<Long> idModelos) {
        this.idModelos = idModelos;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MarcaDTO marcaDTO = (MarcaDTO) o;
        return Objects.equals(idMarca, marcaDTO.idMarca) && Objects.equals(nombreMarca, marcaDTO.nombreMarca) && Objects.equals(idModelos, marcaDTO.idModelos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idMarca, nombreMarca, idModelos);
    }

    @Override
    public String toString() {
        return "MarcaDTO{" +
                "idMarca=" + idMarca +
                ", nombreMarca='" + nombreMarca + '\'' +
                '}';
    }
}
