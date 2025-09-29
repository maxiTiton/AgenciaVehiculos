package utn.frc.backend.tpi.pruebas.domain.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="Marcas")
public class Marca {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long ID;

    @Column(name="NOMBRE", nullable=false)
    private String NOMBRE;

    @OneToMany(mappedBy="marca",cascade = CascadeType.ALL)
    private List<Modelo> modelos = new ArrayList<>();

    // Constructor por defecto
    public Marca() {}

    // Constructor completo
    public Marca(Long ID, String NOMBRE, List<Modelo> modelos) {
        this.ID = ID;
        this.NOMBRE = NOMBRE;
        this.modelos = modelos;
    }

    // Getters y Setters
    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getNOMBRE() {
        return NOMBRE;
    }

    public void setNOMBRE(String NOMBRE) {
        this.NOMBRE = NOMBRE;
    }

    public List<Modelo> getModelos() {
        return modelos;
    }

    public void setModelos(List<Modelo> modelos) {
        this.modelos = modelos;
    }

    // Método toString
    @Override
    public String toString() {
        return "Marca{" +
                "ID=" + ID +
                ", NOMBRE='" + NOMBRE + '\'' +
                ", modelos=" + modelos +
                '}';
    }
}
