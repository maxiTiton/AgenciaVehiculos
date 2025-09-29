package utn.frc.backend.tpi.pruebas.services;

import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import utn.frc.backend.tpi.pruebas.domain.dto.PosicionDTO;
import utn.frc.backend.tpi.pruebas.domain.entities.Posicion;
import utn.frc.backend.tpi.pruebas.domain.entities.Vehiculo;
import utn.frc.backend.tpi.pruebas.repositories.PosicionRepository;
import utn.frc.backend.tpi.pruebas.repositories.VehiculoRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class PosicionService {
    private final PosicionRepository posicionRepository;
    private final VehiculoRepository vehiculoRepository;
    private final ModelMapper modelMapper;
    @Autowired
    public PosicionService(PosicionRepository posicionRepository, VehiculoRepository vehiculoRepository, ModelMapper modelMapper) {
        this.posicionRepository = posicionRepository;
        this.vehiculoRepository = vehiculoRepository;
        this.modelMapper = modelMapper;
    }
    public List<PosicionDTO> getAllPosicion(){
        List<Posicion> posiciones = posicionRepository.findAll();
        List<PosicionDTO> posicionDTOs = new ArrayList<>();

        for (Posicion posicion : posiciones) {
            PosicionDTO posicionDTO = modelMapper.map(posicion, PosicionDTO.class);
            posicionDTOs.add(posicionDTO);
        }
        return posicionDTOs;
    }
    public PosicionDTO createPosicion(PosicionDTO posicionDTO) {
        Vehiculo vehiculo = vehiculoRepository.findById(posicionDTO.getIdVehiculo())
                .orElseThrow(() -> new EntityNotFoundException("Vehiculo con ID " + posicionDTO.getIdVehiculo() + " no encontrado"));
        Posicion nuevaPosicion = new Posicion();
        nuevaPosicion.setVehiculo(vehiculo);
        nuevaPosicion.setFECHA_HORA(LocalDateTime.parse(posicionDTO.getFechaHora()));
        nuevaPosicion.setLATITUD(Double.valueOf(posicionDTO.getLatitud()));
        nuevaPosicion.setLONGITUD(Double.valueOf(posicionDTO.getLongitud()));

        // Guardar la nueva posición en la base de datos
        Posicion posicionGuardada = posicionRepository.save(nuevaPosicion);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String fechaHoraStr = posicionGuardada.getFECHA_HORA().format(formatter);
        PosicionDTO posicionGuardadaDTO = new PosicionDTO(
                posicionGuardada.getID(),
                posicionGuardada.getVehiculo().getID(),
                fechaHoraStr,
                posicionGuardada.getLATITUD().intValue(),
                posicionGuardada.getLONGITUD().intValue()
        );

        return posicionGuardadaDTO;
    }
    public void deletePosicion(Long id) {
        if (!posicionRepository.existsById(id)) {
            throw new EntityNotFoundException("Posicion no encontrada con el id: " + id);
        }
        posicionRepository.deleteById(id);
    }
}
