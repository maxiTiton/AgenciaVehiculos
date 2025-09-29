package utn.frc.backend.tpi.pruebas.configuracionAgencia.domain.entities;

public class ZonaRestringida {

    private Coordenadas noroeste;
    private Coordenadas sureste;

    // Getters y setters
    public Coordenadas getNoroeste() {
        return noroeste;
    }

    public void setNoroeste(Coordenadas noroeste) {
        this.noroeste = noroeste;
    }

    public Coordenadas getSureste() {
        return sureste;
    }

    public void setSureste(Coordenadas sureste) {
        this.sureste = sureste;
    }
}
