package utn.frc.backend.tpi.notificacion.domain.entities;

import jakarta.persistence.*;
import utn.frc.backend.tpi.pruebas.domain.entities.Interesado;

import java.util.Objects;

@Entity
@Table(name="Notificacion")
public class Notificacion {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(name="Mensaje",nullable = false)
    private String mensaje;

    @OneToOne
    @JoinColumn(name="interesado",nullable = false)
    private Interesado interesado;

    public Notificacion() {}

    public Notificacion(Long id, String mensaje, Interesado interesado) {
        this.id = id;
        this.mensaje = mensaje;
        this.interesado = interesado;
    }

    public Long getId() {
        return id;
    }

    public String getMensaje() {
        return mensaje;
    }

    public Interesado getInteresado() {
        return interesado;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public void setInteresado(Interesado interesado) {
        this.interesado = interesado;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Notificacion that = (Notificacion) o;
        return Objects.equals(id, that.id) && Objects.equals(mensaje, that.mensaje) && Objects.equals(interesado, that.interesado);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, mensaje, interesado);
    }

    @Override
    public String toString() {
        return "Notificacion{" +
                "id=" + id +
                ", mensaje='" + mensaje + '\'' +
                ", interesado=" + interesado +
                '}';
    }
}
