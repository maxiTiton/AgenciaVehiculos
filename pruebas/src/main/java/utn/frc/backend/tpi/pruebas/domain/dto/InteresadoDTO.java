package utn.frc.backend.tpi.pruebas.domain.dto;

import java.time.LocalDateTime;
import java.util.List;

public class InteresadoDTO {
    private Long idInteresado;
    private String tipoDocumento;
    private String documento;
    private String nombreInteresado;
    private String apellidoInteresado;
    private boolean restringido;
    private Integer nroLicencia;
    private LocalDateTime fechaVencimientoLicencia;
    private List<PruebaDTO> pruebas;

    // Constructor por defecto
    public InteresadoDTO() {}

    // Constructor con todos los campos
    public InteresadoDTO(Long idInteresado, String tipoDocumento, String documento, String nombreInteresado,
                         String apellidoInteresado, boolean restringido, Integer nroLicencia,
                         LocalDateTime fechaVencimientoLicencia, List<PruebaDTO> pruebas) {
        this.idInteresado = idInteresado;
        this.tipoDocumento = tipoDocumento;
        this.documento = documento;
        this.nombreInteresado = nombreInteresado;
        this.apellidoInteresado = apellidoInteresado;
        this.restringido = restringido;
        this.nroLicencia = nroLicencia;
        this.fechaVencimientoLicencia = fechaVencimientoLicencia;
        this.pruebas = pruebas;
    }

    // Getters y Setters
    public Long getIdInteresado() {
        return idInteresado;
    }

    public void setIdInteresado(Long idInteresado) {
        this.idInteresado = idInteresado;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombreInteresado() {
        return nombreInteresado;
    }

    public void setNombreInteresado(String nombreInteresado) {
        this.nombreInteresado = nombreInteresado;
    }

    public String getApellidoInteresado() {
        return apellidoInteresado;
    }

    public void setApellidoInteresado(String apellidoInteresado) {
        this.apellidoInteresado = apellidoInteresado;
    }

    public boolean isRestringido() {
        return restringido;
    }

    public void setRestringido(boolean restringido) {
        this.restringido = restringido;
    }

    public Integer getNroLicencia() {
        return nroLicencia;
    }

    public void setNroLicencia(Integer nroLicencia) {
        this.nroLicencia = nroLicencia;
    }

    public LocalDateTime getFechaVencimientoLicencia() {
        return fechaVencimientoLicencia;
    }

    public void setFechaVencimientoLicencia(LocalDateTime fechaVencimientoLicencia) {
        this.fechaVencimientoLicencia = fechaVencimientoLicencia;
    }

    public List<PruebaDTO> getPruebas() {
        return pruebas;
    }

    public void setPruebas(List<PruebaDTO> pruebas) {
        this.pruebas = pruebas;
    }
}
