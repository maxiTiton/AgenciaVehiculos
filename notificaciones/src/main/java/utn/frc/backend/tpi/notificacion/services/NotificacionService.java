package utn.frc.backend.tpi.notificacion.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import utn.frc.backend.tpi.notificacion.domain.dto.NotificacionDTO;
import utn.frc.backend.tpi.notificacion.domain.entities.Notificacion;
import utn.frc.backend.tpi.notificacion.repositories.NotificacionRepository;
import org.modelmapper.ModelMapper;

import java.util.ArrayList;
import java.util.List;

@Service
public class NotificacionService {

    private final WebClient.Builder webClientBuilder;
    private final NotificacionRepository notificacionRepository;
    private final ModelMapper modelMapper;

    // Inyectamos el valor del API Gateway para Pruebas
    @Value("${api.gateway.url.pruebas}")
    private String apiGatewayUrlPruebas;

    public NotificacionService(WebClient.Builder webClientBuilder,
                                 NotificacionRepository notificacionRepository,
                                 ModelMapper modelMapper) {
        this.webClientBuilder = webClientBuilder;
        this.notificacionRepository = notificacionRepository;
        this.modelMapper = modelMapper;
    }

    // Método para obtener las pruebas en curso desde el microservicio de Pruebas a través del API Gateway
    public Mono<String> obtenerPruebasEnCurso() {
        return webClientBuilder.baseUrl(apiGatewayUrlPruebas)
                .build()
                .get()
                .uri("/pruebas/en-curso") // Ruta al microservicio de Pruebas
                .retrieve()
                .bodyToMono(String.class); // Puedes cambiar String por el DTO de respuesta correspondiente
    }

    // Método para obtener todas las notificaciones
    public List<NotificacionDTO> obtenerNotificaciones() {
        List<Notificacion> notificaciones = notificacionRepository.findAll();
        List<NotificacionDTO> notificacionDTOs = new ArrayList<>();

        for (Notificacion notificacion : notificaciones) {
            NotificacionDTO notificacionDTO = modelMapper.map(notificacion, NotificacionDTO.class);
            notificacionDTOs.add(notificacionDTO);
        }
        return notificacionDTOs;
    }

    // Método para obtener las notificaciones junto con la información de las pruebas
    public Mono<List<NotificacionDTO>> obtenerNotificacionesConPruebas() {
        // Primero obtenemos las notificaciones
        List<NotificacionDTO> notificaciones = obtenerNotificaciones();

        // Ahora obtenemos las pruebas en curso desde el microservicio de Pruebas
        Mono<String> pruebasMono = obtenerPruebasEnCurso();

        // En este punto, puedes hacer algún procesamiento adicional de los datos si es necesario
        // Por ejemplo, asociar las pruebas con las notificaciones antes de devolverlas

        // Para simplificar, devolvemos solo las notificaciones
        return pruebasMono.map(pruebas -> {
            // Lógica para combinar notificaciones con las pruebas si es necesario
            // Aquí simplemente devolvemos las notificaciones como ejemplo
            return notificaciones;
        });
    }
}

