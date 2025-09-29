Arquitectura del Sistema
El proyecto sigue una arquitectura de microservicios compuesta por:

API Gateway (Puerto 8080) - Punto de entrada único
Microservicio de Pruebas (Puerto 8081) - Lógica de negocio principal
Microservicio de Notificaciones (Puerto 8082) - Sistema de mensajería
Stack Tecnológico Utilizado
Backend Framework:
Spring Boot 3.1.5 - Framework principal para microservicios
Spring Cloud Gateway - API Gateway para enrutamiento y balanceo de carga
Spring Security + OAuth2 - Autenticación y autorización con JWT
Spring Data JPA - Persistencia y manejo de datos
Spring WebFlux - Programación reactiva para el gateway
Base de Datos:
SQLite - Base de datos ligera para desarrollo y testing
Hibernate - ORM para mapeo objeto-relacional
Seguridad:
OAuth2 Resource Server - Validación de tokens JWT
Keycloak (UTN) - Servidor de autenticación externo
Control de acceso basado en roles - Autorización granular por endpoints
Herramientas de Desarrollo:
Java 17 - Versión LTS de Java
Maven - Gestión de dependencias y construcción
Lombok - Reducción de código boilerplate
ModelMapper - Mapeo entre DTOs y entidades
SpringDoc OpenAPI - Documentación automática de APIs
Comunicación entre Servicios:
WebClient - Cliente HTTP reactivo para comunicación inter-servicios
REST APIs - Arquitectura de servicios web
Monitoreo y Observabilidad:
Spring Boot Actuator - Métricas y health checks
Logging configurado - Trazabilidad de operaciones
Características Técnicas Destacadas
Microservicios independientes con bases de datos separadas
Patrón API Gateway para centralizar el acceso
Seguridad integrada con autenticación externa
Arquitectura hexagonal con separación de responsabilidades (DTOs, Services, Controllers)
Configuración centralizada por microservicio
Programación reactiva en el gateway
