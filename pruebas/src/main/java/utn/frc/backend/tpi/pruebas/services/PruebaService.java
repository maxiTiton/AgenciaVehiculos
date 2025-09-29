package utn.frc.backend.tpi.pruebas.services;

import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utn.frc.backend.tpi.pruebas.domain.dto.PruebaDTO;
import utn.frc.backend.tpi.pruebas.domain.entities.Empleado;
import utn.frc.backend.tpi.pruebas.domain.entities.Interesado;
import utn.frc.backend.tpi.pruebas.domain.entities.Prueba;
import utn.frc.backend.tpi.pruebas.domain.entities.Vehiculo;
import utn.frc.backend.tpi.pruebas.repositories.EmpleadoRepository;
import utn.frc.backend.tpi.pruebas.repositories.InteresadoRepository;
import utn.frc.backend.tpi.pruebas.repositories.PruebaRepository;
import utn.frc.backend.tpi.pruebas.repositories.VehiculoRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PruebaService {
    private final PruebaRepository pruebaRepository;
    private final VehiculoRepository vehiculoRepository;
    private final InteresadoRepository interesadoRepository;
    private final EmpleadoRepository empleadoRepository;
    private final ModelMapper modelMapper;

    @Autowired
    public PruebaService(PruebaRepository pruebaRepository, VehiculoRepository vehiculoRepository, InteresadoRepository interesadoRepository, EmpleadoRepository empleadoRepository, ModelMapper modelMapper) {
        this.pruebaRepository = pruebaRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.interesadoRepository = interesadoRepository;
        this.empleadoRepository = empleadoRepository;
        this.modelMapper = modelMapper;
    }
    public List<PruebaDTO> getAllPruebas() {
        List<Prueba> pruebas = pruebaRepository.findAll();
        List<PruebaDTO> pruebaDTOs = new ArrayList<>();

        for (Prueba prueba : pruebas) {
            PruebaDTO pruebaDTO = modelMapper.map(prueba, PruebaDTO.class);
            pruebaDTOs.add(pruebaDTO);
        }
        return pruebaDTOs;
    }
    public PruebaDTO getPruebaById(Long id) {
        Optional<Prueba> pruebaOpt = pruebaRepository.findById(id);
        if (pruebaOpt.isEmpty()) {
            throw new EntityNotFoundException("Prueba no encontrada con el id: " + id);
        }
        Prueba prueba = pruebaOpt.get();
        return modelMapper.map(prueba, PruebaDTO.class);
    }
    @Transactional
    public PruebaDTO addPrueba(PruebaDTO pruebaDTO) {
        if (pruebaDTO.getFechaHoraInicio() == null || pruebaDTO.getFechaHoraFin() == null || pruebaDTO.getComentarios() == null) {
            throw new IllegalArgumentException("La fecha de inicio y de fin son obligatorias");
        }
        Vehiculo vehiculo = vehiculoRepository.findById(pruebaDTO.getIdVehiculo())
                .orElseThrow(() -> new IllegalArgumentException("Vehículo no encontrado con el ID: " + pruebaDTO.getIdVehiculo()));
        Interesado interesado = interesadoRepository.findById(pruebaDTO.getIdInteresado())
                .orElseThrow(() -> new IllegalArgumentException("Interesado no encontrado con el ID: " + pruebaDTO.getIdInteresado()));
        Empleado empleado = empleadoRepository.findById(pruebaDTO.getIdEmpleado())
                .orElseThrow(() -> new IllegalArgumentException("Empleado no encontrado con el ID: " + pruebaDTO.getIdEmpleado()));
        if (interesado.isRESTRINGIDO()) {
            throw new IllegalArgumentException("El interesado está restringido y no puede realizar pruebas");
        }
        if (interesado.getFECHA_VENCIMIENTO_LICENCIA().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("La licencia del interesado está vencida");
        }
        List<Prueba> pruebasExistentes = pruebaRepository.findByVehiculoAndFechaHoraInicioBetween(
                vehiculo, pruebaDTO.getFechaHoraInicio(), pruebaDTO.getFechaHoraFin());
        if (!pruebasExistentes.isEmpty()) {
            throw new IllegalArgumentException("El vehículo ya está siendo probado en este horario");
        }
        Prueba prueba = new Prueba();
        prueba.setVehiculo(vehiculo);
        prueba.setInteresado(interesado);
        prueba.setEmpleado(empleado);
        prueba.setFechaHoraInicio(pruebaDTO.getFechaHoraInicio());
        prueba.setFechaHoraFin(pruebaDTO.getFechaHoraFin());
        prueba.setComentarios(pruebaDTO.getComentarios());

        prueba = pruebaRepository.save(prueba);

        return modelMapper.map(prueba, PruebaDTO.class);
    }
    public void deletePrueba(Long id) {
        if (!pruebaRepository.existsById(id)) {
            throw new EntityNotFoundException("Prueba no encontrada con el id: " + id);
        }
        pruebaRepository.deleteById(id);
    }
    public List<PruebaDTO> getPruebasEnCurso() {
        LocalDateTime now = LocalDateTime.now();
        List<Prueba> pruebasEnCurso = pruebaRepository.findPruebasEnCurso(now);

        return pruebasEnCurso.stream()
                .map(prueba -> modelMapper.map(prueba, PruebaDTO.class))
                .collect(Collectors.toList());
    }
    public PruebaDTO finalizarPrueba(Long idPrueba, String comentarioFinal) {
        Prueba prueba = pruebaRepository.findById(idPrueba)
                .orElseThrow(() -> new EntityNotFoundException("Prueba no encontrada con el id: " + idPrueba));
        if (prueba.getFechaHoraFin() != null) {
            throw new IllegalArgumentException("La prueba ya está finalizada.");
        }
        prueba.setComentarios(comentarioFinal);
        prueba.setFechaHoraFin(LocalDateTime.now());
        prueba = pruebaRepository.save(prueba);
        return modelMapper.map(prueba, PruebaDTO.class);
    }
}
