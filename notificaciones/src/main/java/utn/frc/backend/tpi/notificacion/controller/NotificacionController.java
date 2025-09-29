package utn.frc.backend.tpi.notificacion.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import utn.frc.backend.tpi.notificacion.domain.dto.NotificacionDTO;
import utn.frc.backend.tpi.notificacion.services.NotificacionService;

import java.util.List;

@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {
    @Autowired
    private NotificacionService notificacionService;
    @GetMapping
    public List<NotificacionDTO> getNotificaciones(){return notificacionService.getNotificaciones();}
}
