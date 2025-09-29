package utn.frc.backend.tpi.pruebas.domain.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="Empleados")
public class Empleado {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="LEGAJO")
    private Long ID_EMPLEADO;

    @Column(name="NOMBRE", nullable=false)
    private String NOMBRE_EMPLEADO;

    @Column(name="APELLIDO", nullable=false)
    private String APELLIDO_EMPLEADO;

    @Column(name="TELEFONO_CONTACTO", nullable=false)
    private String TELEFONO_EMPLEADO;

    @OneToMany(mappedBy="empleado",cascade = CascadeType.ALL)
    private List<Prueba> pruebas = new ArrayList<>();

    // Constructor vacío
    public Empleado() {
    }

    // Constructor con todos los parámetros
    public Empleado(Long ID_EMPLEADO, String NOMBRE_EMPLEADO, String APELLIDO_EMPLEADO, String TELEFONO_EMPLEADO, List<Prueba> pruebas) {
        this.ID_EMPLEADO = ID_EMPLEADO;
        this.NOMBRE_EMPLEADO = NOMBRE_EMPLEADO;
        this.APELLIDO_EMPLEADO = APELLIDO_EMPLEADO;
        this.TELEFONO_EMPLEADO = TELEFONO_EMPLEADO;
        this.pruebas = pruebas;
    }

    // Getter y setter para ID_EMPLEADO
    public Long getID_EMPLEADO() {
        return ID_EMPLEADO;
    }

    public void setID_EMPLEADO(Long ID_EMPLEADO) {
        this.ID_EMPLEADO = ID_EMPLEADO;
    }

    // Getter y setter para NOMBRE_EMPLEADO
    public String getNOMBRE_EMPLEADO() {
        return NOMBRE_EMPLEADO;
    }

    public void setNOMBRE_EMPLEADO(String NOMBRE_EMPLEADO) {
        this.NOMBRE_EMPLEADO = NOMBRE_EMPLEADO;
    }

    // Getter y setter para APELLIDO_EMPLEADO
    public String getAPELLIDO_EMPLEADO() {
        return APELLIDO_EMPLEADO;
    }

    public void setAPELLIDO_EMPLEADO(String APELLIDO_EMPLEADO) {
        this.APELLIDO_EMPLEADO = APELLIDO_EMPLEADO;
    }

    // Getter y setter para TELEFONO_EMPLEADO
    public String getTELEFONO_EMPLEADO() {
        return TELEFONO_EMPLEADO;
    }

    public void setTELEFONO_EMPLEADO(String TELEFONO_EMPLEADO) {
        this.TELEFONO_EMPLEADO = TELEFONO_EMPLEADO;
    }

    // Getter y setter para pruebas
    public List<Prueba> getPruebas() {
        return pruebas;
    }

    public void setPruebas(List<Prueba> pruebas) {
        this.pruebas = pruebas;
    }

    @Override
    public String toString() {
        return "Empleados{" +
                "ID_EMPLEADO=" + ID_EMPLEADO +
                ", NOMBRE_EMPLEADO='" + NOMBRE_EMPLEADO + '\'' +
                ", APELLIDO_EMPLEADO='" + APELLIDO_EMPLEADO + '\'' +
                ", TELEFONO_EMPLEADO='" + TELEFONO_EMPLEADO + '\'' +
                '}';
    }
}
