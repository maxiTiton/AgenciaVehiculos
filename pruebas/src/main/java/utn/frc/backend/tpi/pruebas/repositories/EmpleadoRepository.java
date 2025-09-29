package utn.frc.backend.tpi.pruebas.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import utn.frc.backend.tpi.pruebas.domain.entities.Empleado;

import java.util.Optional;

public interface EmpleadoRepository extends JpaRepository<Empleado,Long> {
    Optional<Empleado> findById(Long id);
}
