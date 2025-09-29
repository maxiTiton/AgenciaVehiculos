package utn.frc.backend.tpi.pruebas.services;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import utn.frc.backend.tpi.pruebas.domain.dto.EmpleadoDTO;
import utn.frc.backend.tpi.pruebas.domain.entities.Empleado;
import utn.frc.backend.tpi.pruebas.domain.entities.Prueba;
import utn.frc.backend.tpi.pruebas.mapper.EmpleadoMapper;
import utn.frc.backend.tpi.pruebas.repositories.EmpleadoRepository;
import utn.frc.backend.tpi.pruebas.repositories.PruebaRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmpleadoService {
    private final EmpleadoRepository empleadoRepository;
    private final ModelMapper modelMapper;
    private final PruebaRepository pruebaRepository;
    private final EmpleadoMapper empleadoMapper;
    private static final Logger logger = LoggerFactory.getLogger(EmpleadoService.class); // Logger para la clase EmpleadoService

    @Autowired
    public EmpleadoService(EmpleadoRepository empleadoRepository, ModelMapper modelMapper, PruebaRepository pruebaRepository, EmpleadoMapper empleadoMapper) {
        this.empleadoRepository = empleadoRepository;
        this.modelMapper = modelMapper;
        this.pruebaRepository = pruebaRepository;
        this.empleadoMapper = empleadoMapper;
    }

    public List<EmpleadoDTO> getAllEmpleados() {
        List<Empleado> empleados = empleadoRepository.findAll();
        List<EmpleadoDTO> empleadoDTOs = new ArrayList<>();

        for (Empleado empleado : empleados) {
            EmpleadoDTO empleadoDTO = modelMapper.map(empleado, EmpleadoDTO.class);
            empleadoDTOs.add(empleadoDTO);
        }

        return empleadoDTOs;
    }

    public EmpleadoDTO createEmpleado(EmpleadoDTO empleadoDTO) {
        logger.info("EmpleadoDTO recibido: {}", empleadoDTO);
        logger.info("NOMBRE:{}", empleadoDTO.getNombreEmpleado());
        logger.info("APELLIDO:{}", empleadoDTO.getApellidoEmpleado());
        Empleado empleado = empleadoMapper.toEmpleado(empleadoDTO);
        if (empleado.getNOMBRE_EMPLEADO() == null) {
            logger.error("El nombre del empleado es null. No se puede guardar.");
            throw new IllegalArgumentException("El nombre del empleado no puede ser null");
        }
        if (empleado.getAPELLIDO_EMPLEADO() == null) {
            logger.error("El apellido del empleado es null. No se puede guardar.");
            throw new IllegalArgumentException("El apellido del empleado no puede ser null");
        }
        if (empleado.getTELEFONO_EMPLEADO() == null) {
            logger.error("El teléfono del empleado es null. No se puede guardar.");
            throw new IllegalArgumentException("El teléfono del empleado no puede ser null");
        }
        if (empleadoDTO.getPruebasIds() != null && !empleadoDTO.getPruebasIds().isEmpty()) {
            List<Prueba> pruebas = new ArrayList<>();
            for (Long pruebaId : empleadoDTO.getPruebasIds()) {
                Prueba prueba = pruebaRepository.findById(pruebaId).orElse(null);
                if (prueba != null) {
                    pruebas.add(prueba);
                } else {
                    logger.warn("Prueba con ID {} no encontrada", pruebaId);
                }
            }
            empleado.setPruebas(pruebas);
        }
        Empleado empleadoGuardado = empleadoRepository.save(empleado);
        EmpleadoDTO empleadoDTOResponse = empleadoMapper.toEmpleadoDTO(empleadoGuardado);
        logger.info("EmpleadoDTO guardado: {}", empleadoDTOResponse);
        return empleadoDTOResponse;
    }
}