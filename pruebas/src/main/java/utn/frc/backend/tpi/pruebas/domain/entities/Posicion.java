package utn.frc.backend.tpi.pruebas.domain.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="Posiciones")
public class Posicion {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long ID;

    @Column(name="FECHA_HORA", nullable=false)
    private LocalDateTime FECHA_HORA;

    @Column(name="LATITUD", nullable=false)
    private Double LATITUD;

    @Column(name="LONGITUD", nullable=false)
    private Double LONGITUD;

    @ManyToOne
    @JoinColumn(name="ID_VEHICULO", referencedColumnName="ID")
    private Vehiculo vehiculo;

    // Constructor por defecto
    public Posicion() {}

    // Constructor completo
    public Posicion(Long ID, LocalDateTime FECHA_HORA, Double LATITUD, Double LONGITUD, Vehiculo vehiculo) {
        this.ID = ID;
        this.FECHA_HORA = FECHA_HORA;
        this.LATITUD = LATITUD;
        this.LONGITUD = LONGITUD;
        this.vehiculo = vehiculo;
    }

    // Getters y Setters
    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public LocalDateTime getFECHA_HORA() {
        return FECHA_HORA;
    }

    public void setFECHA_HORA(LocalDateTime FECHA_HORA) {
        this.FECHA_HORA = FECHA_HORA;
    }

    public Double getLATITUD() {
        return LATITUD;
    }

    public void setLATITUD(Double LATITUD) {
        this.LATITUD = LATITUD;
    }

    public Double getLONGITUD() {
        return LONGITUD;
    }

    public void setLONGITUD(Double LONGITUD) {
        this.LONGITUD = LONGITUD;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    // Método toString
    @Override
    public String toString() {
        return "Posicion{" +
                "ID=" + ID +
                ", FECHA_HORA=" + FECHA_HORA +
                ", LATITUD=" + LATITUD +
                ", LONGITUD=" + LONGITUD +
                ", vehiculo=" + vehiculo +
                '}';
    }
}
