package utn.frc.backend.tpi.notificacion.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import utn.frc.backend.tpi.notificacion.domain.entities.Notificacion;

public interface NotificacionRepository extends JpaRepository<Notificacion,Long> {
}