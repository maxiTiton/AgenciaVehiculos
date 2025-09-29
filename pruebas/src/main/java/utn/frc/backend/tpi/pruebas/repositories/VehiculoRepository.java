package utn.frc.backend.tpi.pruebas.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import utn.frc.backend.tpi.pruebas.domain.entities.Vehiculo;

public interface VehiculoRepository extends JpaRepository<Vehiculo,Long> {
}
