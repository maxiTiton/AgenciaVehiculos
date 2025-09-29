package utn.frc.backend.tpi.pruebas.configuracionAgencia.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import utn.frc.backend.tpi.pruebas.configuracionAgencia.domain.entities.ConfiguracionAgencia;

@Service
public class ConfiguracionService {

    private final RestTemplate restTemplate;

    @Autowired
    public ConfiguracionService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ConfiguracionAgencia obtenerConfiguracionAgencia() {
        String url = "https://labsys.frc.utn.edu.ar/apps-disponibilizadas/backend/api/v1/configuracion/";  // URL de la API
        ResponseEntity<ConfiguracionAgencia> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                ConfiguracionAgencia.class
        );
        return response.getBody();
    }
}

