package utn.frc.backend.tpi.pruebas.configuracionAgencia.domain.entities;

import java.util.List;

public class ConfiguracionAgencia {

    private Coordenadas coordenadasAgencia;
    private int radioAdmitidoKm;
    private List<ZonaRestringida> zonasRestringidas;

    public ConfiguracionAgencia() {};
    public ConfiguracionAgencia(Coordenadas coordenadasAgencia, int radioAdmitidoKm, List<ZonaRestringida> zonasRestringidas) {
        this.coordenadasAgencia = coordenadasAgencia;
        this.radioAdmitidoKm = radioAdmitidoKm;
        this.zonasRestringidas = zonasRestringidas;
    }

    // Getters y setters
    public Coordenadas getCoordenadasAgencia() {
        return coordenadasAgencia;
    }

    public void setCoordenadasAgencia(Coordenadas coordenadasAgencia) {
        this.coordenadasAgencia = coordenadasAgencia;
    }

    public int getRadioAdmitidoKm() {
        return radioAdmitidoKm;
    }

    public void setRadioAdmitidoKm(int radioAdmitidoKm) {
        this.radioAdmitidoKm = radioAdmitidoKm;
    }

    public List<ZonaRestringida> getZonasRestringidas() {
        return zonasRestringidas;
    }

    public void setZonasRestringidas(List<ZonaRestringida> zonasRestringidas) {
        this.zonasRestringidas = zonasRestringidas;
    }
}
