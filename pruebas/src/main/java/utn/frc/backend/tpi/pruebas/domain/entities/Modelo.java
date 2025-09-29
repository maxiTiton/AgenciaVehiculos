package utn.frc.backend.tpi.pruebas.domain.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Modelos")
public class Modelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ID_MARCA", referencedColumnName = "ID")
    private Marca marca;

    @Column(name = "DESCRIPCION", nullable = false)
    private String descripcion;

    @OneToMany(mappedBy = "modelo",cascade = CascadeType.ALL)
    private List<Vehiculo> vehiculos = new ArrayList<>();

    public Modelo() {}

    public Modelo(Long id, Marca marca, String descripcion, List<Vehiculo> vehiculos) {
        this.id = id;
        this.marca = marca;
        this.descripcion = descripcion;
        this.vehiculos = vehiculos;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public void setVehiculos(List<Vehiculo> vehiculos) {
        this.vehiculos = vehiculos;
    }

    // Método toString
    @Override
    public String toString() {
        return "Modelo{" +
                "id=" + id +
                ", marca=" + marca +
                ", descripcion='" + descripcion + '\'' +
                ", vehiculos=" + vehiculos +
                '}';
    }
}
