package utn.frc.backend.tpi.pruebas.configuracionAgencia.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import utn.frc.backend.tpi.pruebas.configuracionAgencia.domain.entities.ConfiguracionAgencia;
import utn.frc.backend.tpi.pruebas.configuracionAgencia.services.ConfiguracionService;

@RestController
@RequestMapping("/api/configuracion")
public class ConfiguracionController {

    private final ConfiguracionService configuracionService;

    @Autowired
    public ConfiguracionController(ConfiguracionService configuracionService) {
        this.configuracionService = configuracionService;
    }

    @GetMapping
    public ConfiguracionAgencia obtenerConfiguracion() {
        return configuracionService.obtenerConfiguracionAgencia();
    }
}
