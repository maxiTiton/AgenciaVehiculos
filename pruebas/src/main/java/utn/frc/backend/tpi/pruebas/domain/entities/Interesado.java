package utn.frc.backend.tpi.pruebas.domain.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Interesados")
public class Interesado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID") // Cambiado para coincidir con la base de datos
    private Long ID;

    @Column(name = "TIPO_DOCUMENTO", nullable = false)
    private String TIPO_DOCUMENTO = "DNI"; // Valor predeterminado

    @Column(name = "DOCUMENTO", nullable = false)
    private String DOCUMENTO; // Cambiado a String para coincidir con TEXT(10)

    @Column(name = "NOMBRE", nullable = false)
    private String NOMBRE; // Cambiado para coincidir con la columna en la base de datos

    @Column(name = "APELLIDO", nullable = false)
    private String APELLIDO; // Cambiado para coincidir con la columna en la base de datos

    @Column(name = "RESTRINGIDO", nullable = false)
    private boolean RESTRINGIDO;

    @Column(name = "NRO_LICENCIA", nullable = false)
    private Integer NRO_LICENCIA;

    @Column(name = "FECHA_VENCIMIENTO_LICENCIA", nullable = false)
    private LocalDateTime FECHA_VENCIMIENTO_LICENCIA; // Cambiado a LocalDateTime para coincidir con TIMESTAMP

    @OneToMany(mappedBy = "interesado",cascade = CascadeType.ALL)
    private List<Prueba> pruebas = new ArrayList<>();

    // Constructor por defecto
    public Interesado() {
    }

    // Constructor con todos los campos
    public Interesado(Long ID, String TIPO_DOCUMENTO, String DOCUMENTO, String NOMBRE, String APELLIDO,
                      boolean RESTRINGIDO, Integer NRO_LICENCIA, LocalDateTime FECHA_VENCIMIENTO_LICENCIA,
                      List<Prueba> pruebas) {
        this.ID = ID;
        this.TIPO_DOCUMENTO = TIPO_DOCUMENTO;
        this.DOCUMENTO = DOCUMENTO;
        this.NOMBRE = NOMBRE;
        this.APELLIDO = APELLIDO;
        this.RESTRINGIDO = RESTRINGIDO;
        this.NRO_LICENCIA = NRO_LICENCIA;
        this.FECHA_VENCIMIENTO_LICENCIA = FECHA_VENCIMIENTO_LICENCIA;
        this.pruebas = pruebas;
    }

    // Getters y Setters
    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getTIPO_DOCUMENTO() {
        return TIPO_DOCUMENTO;
    }

    public void setTIPO_DOCUMENTO(String TIPO_DOCUMENTO) {
        this.TIPO_DOCUMENTO = TIPO_DOCUMENTO;
    }

    public String getDOCUMENTO() {
        return DOCUMENTO;
    }

    public void setDOCUMENTO(String DOCUMENTO) {
        this.DOCUMENTO = DOCUMENTO;
    }

    public String getNOMBRE() {
        return NOMBRE;
    }

    public void setNOMBRE(String NOMBRE) {
        this.NOMBRE = NOMBRE;
    }

    public String getAPELLIDO() {
        return APELLIDO;
    }

    public void setAPELLIDO(String APELLIDO) {
        this.APELLIDO = APELLIDO;
    }

    public boolean isRESTRINGIDO() {
        return RESTRINGIDO;
    }

    public void setRESTRINGIDO(boolean RESTRINGIDO) {
        this.RESTRINGIDO = RESTRINGIDO;
    }

    public Integer getNRO_LICENCIA() {
        return NRO_LICENCIA;
    }

    public void setNRO_LICENCIA(Integer NRO_LICENCIA) {
        this.NRO_LICENCIA = NRO_LICENCIA;
    }

    public LocalDateTime getFECHA_VENCIMIENTO_LICENCIA() {
        return FECHA_VENCIMIENTO_LICENCIA;
    }

    public void setFECHA_VENCIMIENTO_LICENCIA(LocalDateTime FECHA_VENCIMIENTO_LICENCIA) {
        this.FECHA_VENCIMIENTO_LICENCIA = FECHA_VENCIMIENTO_LICENCIA;
    }

    public List<Prueba> getPruebas() {
        return pruebas;
    }

    public void setPruebas(List<Prueba> pruebas) {
        this.pruebas = pruebas;
    }
}
