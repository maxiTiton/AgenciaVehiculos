package apiGateway;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springdoc.core.properties.SwaggerUiConfigParameters;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtGrantedAuthoritiesConverterAdapter;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class ApiGatewayConfig {

    @Bean
    public RouteLocator configurarRutas(RouteLocatorBuilder builder) {
        return builder.routes()
                // Microservicio de Pruebas
                .route(p -> p.path("/pruebas/**").uri("http://localhost:8081"))
                // Microservicio de Notificaciones
                .route(p -> p.path("/notificaciones/**").uri("http://localhost:8082"))
                .build();
    }

    @Bean
    public SecurityWebFilterChain filterChain(ServerHttpSecurity http) {
        http.authorizeExchange(exchanges -> exchanges
                // ------------------------------ Roles para Microservicio Pruebas ------------------------------
                // Crear una nueva prueba
                .pathMatchers(HttpMethod.POST, "/pruebas/crear")
                .hasRole("EMPLEADO")

                // Listar pruebas en curso
                .pathMatchers(HttpMethod.GET, "/pruebas/en-curso")
                .hasRole("EMPLEADO")

                // Finalizar una prueba
                .pathMatchers(HttpMethod.PUT, "/pruebas/finalizar/{id}")
                .hasRole("EMPLEADO")

                // Actualizar posición del vehículo
                .pathMatchers(HttpMethod.POST, "/pruebas/posicion")
                .hasRole("VEHICULO")

                // ------------------------------ Roles para Microservicio Notificaciones ------------------------------
                // Enviar notificaciones promocionales
                .pathMatchers(HttpMethod.POST, "/notificaciones/promocion")
                .hasRole("EMPLEADO")

                // Consultar reportes
                .pathMatchers(HttpMethod.GET, "/notificaciones/reportes/**")
                .hasRole("ADMINISTRADOR")

                .anyExchange()
                .authenticated()
        ).oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()));
        return http.build();
    }

    @Bean
    public ReactiveJwtAuthenticationConverter jwtAuthenticationConverter() {
        var jwtAuthenticationConverter = new ReactiveJwtAuthenticationConverter();
        var grantedAuthoritiesConverter = new JwtGrantedAuthoritiesConverter();

        // Se especifica el nombre del claim a analizar
        grantedAuthoritiesConverter.setAuthoritiesClaimName("authorities");

        // Prefijo para roles
        grantedAuthoritiesConverter.setAuthorityPrefix("ROLE_");

        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(
                new ReactiveJwtGrantedAuthoritiesConverterAdapter(grantedAuthoritiesConverter)
        );

        return jwtAuthenticationConverter;
    }
}

// Roles y Niveles de Acceso
//
//    Restricción basada en roles:
//        Cada endpoint tiene asociado un rol específico que controla quién puede acceder:
//            EMPLEADO: Tiene acceso a las operaciones de creación y gestión de pruebas, y envío de notificaciones.
//            VEHICULO: Puede enviar actualizaciones relacionadas con la posición del vehículo.
//            ADMINISTRADOR: Accede a reportes de incidentes y estadísticas.
//        Las rutas usan pathMatchers para definir exactamente qué roles son válidos para cada operación.
//
//    Autenticación y autorización:
//        Se utiliza OAuth2 con tokens JWT para validar usuarios y roles. Esto asegura que:
//            Solo usuarios autenticados pueden acceder al sistema.
//            Los roles (authorities) vienen embebidos en el token JWT y se validan en el gateway.
//
//    Personalización del manejo de roles:
//        El método jwtAuthenticationConverter asegura que los roles se obtengan del claim authorities dentro del JWT.
//        Se utiliza el prefijo ROLE_ para seguir las convenciones de Spring Security.
//
//    Endpoints protegidos:
//        Pruebas: Solo empleados y vehículos tienen acceso según las operaciones.
//        Notificaciones: Exclusivo para empleados y administradores.
//        Todas las demás rutas requieren que el usuario esté autenticado.