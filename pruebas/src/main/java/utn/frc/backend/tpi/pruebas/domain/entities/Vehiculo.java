package utn.frc.backend.tpi.pruebas.domain.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="Vehiculos")
public class Vehiculo {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long ID;

    @Column(name="PATENTE", nullable=false)
    private String PATENTE;

    @ManyToOne
    @JoinColumn(name="ID_MODELO", referencedColumnName="ID")
    private Modelo modelo;

    @OneToMany(mappedBy="vehiculo")
    private List<Prueba> pruebas = new ArrayList<>();

    @OneToMany(mappedBy="vehiculo",cascade = CascadeType.ALL)
    private List<Posicion> posiciones = new ArrayList<>();

    public Vehiculo() {}

    public Vehiculo(Long ID, String PATENTE, Modelo modelo, List<Prueba> pruebas, List<Posicion> posiciones) {
        this.ID = ID;
        this.PATENTE = PATENTE;
        this.modelo = modelo;
        this.pruebas = pruebas;
        this.posiciones = posiciones;
    }

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getPATENTE() {
        return PATENTE;
    }

    public void setPATENTE(String PATENTE) {
        this.PATENTE = PATENTE;
    }

    public Modelo getModelo() {
        return modelo;
    }

    public void setModelo(Modelo modelo) {
        this.modelo = modelo;
    }

    public List<Prueba> getPruebas() {
        return pruebas;
    }

    public void setPruebas(List<Prueba> pruebas) {
        this.pruebas = pruebas;
    }

    public List<Posicion> getPosiciones() {
        return posiciones;
    }

    public void setPosiciones(List<Posicion> posiciones) {
        this.posiciones = posiciones;
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "ID=" + ID +
                ", PATENTE='" + PATENTE + '\'' +
                ", modelo=" + modelo +
                ", pruebas=" + pruebas +
                ", posiciones=" + posiciones +
                '}';
    }
}
