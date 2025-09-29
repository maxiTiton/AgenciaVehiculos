package utn.frc.backend.tpi.pruebas.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import utn.frc.backend.tpi.pruebas.domain.entities.Prueba;
import utn.frc.backend.tpi.pruebas.domain.entities.Vehiculo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface PruebaRepository extends JpaRepository<Prueba,Long> {
    Optional<Prueba> findById(Long id);
    List<Prueba> findByVehiculoAndFechaHoraInicioBetween(Vehiculo vehiculo, LocalDateTime fechaHoraInicio, LocalDateTime fechaHoraFin);
    @Query("SELECT p FROM Prueba p WHERE p.fechaHoraInicio <= :now AND p.fechaHoraFin >= :now")
    List<Prueba> findPruebasEnCurso(@Param("now") LocalDateTime now);
}
