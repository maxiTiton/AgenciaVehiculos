package utn.frc.backend.tpi.pruebas.services;

import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utn.frc.backend.tpi.pruebas.domain.dto.InteresadoDTO;
import utn.frc.backend.tpi.pruebas.domain.dto.PruebaDTO;
import utn.frc.backend.tpi.pruebas.domain.entities.Empleado;
import utn.frc.backend.tpi.pruebas.domain.entities.Interesado;
import utn.frc.backend.tpi.pruebas.domain.entities.Prueba;
import utn.frc.backend.tpi.pruebas.domain.entities.Vehiculo;
import utn.frc.backend.tpi.pruebas.repositories.EmpleadoRepository;
import utn.frc.backend.tpi.pruebas.repositories.InteresadoRepository;
import utn.frc.backend.tpi.pruebas.repositories.VehiculoRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InteresadoService {
    private final InteresadoRepository interesadoRepository;
    private final VehiculoRepository vehiculoRepository;
    private final EmpleadoRepository empleadoRepository;
    private final ModelMapper modelMapper;
    private static final Logger logger = LoggerFactory.getLogger(EmpleadoService.class);
    @Autowired
    public InteresadoService(InteresadoRepository interesadoRepository, VehiculoRepository vehiculoRepository, EmpleadoRepository empleadoRepository, ModelMapper modelMapper) {
        this.interesadoRepository = interesadoRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.empleadoRepository = empleadoRepository;
        this.modelMapper = modelMapper;
    }
    public List<InteresadoDTO> getAllInteresados(){
        List<Interesado> interesados = interesadoRepository.findAll();
        List<InteresadoDTO> interesadoDTOs = new ArrayList<>();

        for (Interesado interesado : interesados) {
            InteresadoDTO interesadoDTO = modelMapper.map(interesado, InteresadoDTO.class);
            interesadoDTOs.add(interesadoDTO);
        }
        return interesadoDTOs;
    }
    @Transactional
    public InteresadoDTO createInteresado(InteresadoDTO interesadoDTO) {
        logger.info("InteresadoDTO recibido: {}", interesadoDTO);

        if (interesadoDTO.getNombreInteresado() == null || interesadoDTO.getNombreInteresado().isEmpty()) {
            throw new IllegalArgumentException("El nombre del interesado no puede ser null o vacío");
        }

        Interesado interesado = new Interesado();
        interesado.setTIPO_DOCUMENTO(interesadoDTO.getTipoDocumento());
        interesado.setDOCUMENTO(interesadoDTO.getDocumento());
        interesado.setNOMBRE(interesadoDTO.getNombreInteresado());
        interesado.setAPELLIDO(interesadoDTO.getApellidoInteresado());
        interesado.setRESTRINGIDO(interesadoDTO.isRestringido());
        interesado.setNRO_LICENCIA(interesadoDTO.getNroLicencia());
        interesado.setFECHA_VENCIMIENTO_LICENCIA(interesadoDTO.getFechaVencimientoLicencia());

        Interesado finalInteresado = interesado;
        List<Prueba> pruebas = interesadoDTO.getPruebas().stream()
                .map(pruebaDTO -> {
                    Prueba prueba = new Prueba();
                    prueba.setIdPrueba(pruebaDTO.getIdPrueba());
                    Vehiculo vehiculo = vehiculoRepository.findById(pruebaDTO.getIdVehiculo()).orElse(null);
                    Interesado pruebaInteresado = interesadoRepository.findById(pruebaDTO.getIdInteresado()).orElse(null);
                    Empleado empleado = empleadoRepository.findById(pruebaDTO.getIdEmpleado()).orElse(null);

                    prueba.setVehiculo(vehiculo);
                    prueba.setInteresado(pruebaInteresado);
                    prueba.setEmpleado(empleado);
                    prueba.setFechaHoraInicio(pruebaDTO.getFechaHoraInicio());
                    prueba.setFechaHoraFin(pruebaDTO.getFechaHoraFin());
                    prueba.setComentarios(pruebaDTO.getComentarios());
                    prueba.setInteresado(finalInteresado);

                    return prueba;
                })
                .collect(Collectors.toList());

        interesado.setPruebas(pruebas);


        interesado = interesadoRepository.save(interesado);

        logger.info("Interesado guardado: {}", interesado);

        return new InteresadoDTO(
                interesado.getID(),
                interesado.getTIPO_DOCUMENTO(),
                interesado.getDOCUMENTO(),
                interesado.getNOMBRE(),
                interesado.getAPELLIDO(),
                interesado.isRESTRINGIDO(),
                interesado.getNRO_LICENCIA(),
                interesado.getFECHA_VENCIMIENTO_LICENCIA(),
                interesado.getPruebas().stream()
                        .map(prueba -> new PruebaDTO(
                                prueba.getIdPrueba(),
                                prueba.getVehiculo() != null ? prueba.getVehiculo().getID() : null,
                                prueba.getInteresado() != null ? prueba.getInteresado().getID() : null,
                                prueba.getEmpleado() != null ? prueba.getEmpleado().getID_EMPLEADO() : null,
                                prueba.getFechaHoraInicio(),
                                prueba.getFechaHoraFin(),
                                prueba.getComentarios()
                        ))
                        .collect(Collectors.toList())
        );
    }

    public void deleteInteresado(Long id) {
        if (!interesadoRepository.existsById(id)) {
            throw new EntityNotFoundException("Interesado no encontrada con el id: " + id);
        }
        interesadoRepository.deleteById(id);
    }
    @Transactional
    public InteresadoDTO updateInteresado(Long id, InteresadoDTO interesadoDTO) {
        var interesadoOptional = interesadoRepository.findById(id);
        if (interesadoOptional.isEmpty()) {
            return null;
        }

        var interesado = interesadoOptional.get();

        interesado.setTIPO_DOCUMENTO(interesadoDTO.getTipoDocumento());
        interesado.setDOCUMENTO(interesadoDTO.getDocumento());
        interesado.setNOMBRE(interesadoDTO.getNombreInteresado());
        interesado.setAPELLIDO(interesadoDTO.getApellidoInteresado());
        interesado.setRESTRINGIDO(interesadoDTO.isRestringido());
        interesado.setNRO_LICENCIA(interesadoDTO.getNroLicencia());
        interesado.setFECHA_VENCIMIENTO_LICENCIA(interesadoDTO.getFechaVencimientoLicencia());

        List<Prueba> pruebasActualizadas = interesadoDTO.getPruebas().stream()
                .map(pruebaDTO -> {
                    Prueba prueba = new Prueba();
                    prueba.setIdPrueba(pruebaDTO.getIdPrueba());
                    Vehiculo vehiculo = vehiculoRepository.findById(pruebaDTO.getIdVehiculo()).orElse(null);
                    Interesado pruebaInteresado = interesadoRepository.findById(pruebaDTO.getIdInteresado()).orElse(null);
                    Empleado empleado = empleadoRepository.findById(pruebaDTO.getIdEmpleado()).orElse(null);

                    prueba.setVehiculo(vehiculo);
                    prueba.setInteresado(pruebaInteresado);
                    prueba.setEmpleado(empleado);
                    prueba.setFechaHoraInicio(pruebaDTO.getFechaHoraInicio());
                    prueba.setFechaHoraFin(pruebaDTO.getFechaHoraFin());
                    prueba.setComentarios(pruebaDTO.getComentarios());
                    prueba.setInteresado(interesado);

                    return prueba;
                })
                .collect(Collectors.toList());

        interesado.setPruebas(pruebasActualizadas);

        interesadoRepository.save(interesado);

        return new InteresadoDTO(
                interesado.getID(),
                interesado.getTIPO_DOCUMENTO(),
                interesado.getDOCUMENTO(),
                interesado.getNOMBRE(),
                interesado.getAPELLIDO(),
                interesado.isRESTRINGIDO(),
                interesado.getNRO_LICENCIA(),
                interesado.getFECHA_VENCIMIENTO_LICENCIA(),
                interesado.getPruebas().stream()
                        .map(prueba -> new PruebaDTO(
                                prueba.getIdPrueba(),
                                prueba.getVehiculo() != null ? prueba.getVehiculo().getID() : null,
                                prueba.getInteresado() != null ? prueba.getInteresado().getID() : null,
                                prueba.getEmpleado() != null ? prueba.getEmpleado().getID_EMPLEADO() : null,
                                prueba.getFechaHoraInicio(),
                                prueba.getFechaHoraFin(),
                                prueba.getComentarios()
                        ))
                        .collect(Collectors.toList())
        );
    }
}
