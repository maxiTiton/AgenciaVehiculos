package utn.frc.backend.tpi.pruebas.services;

import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import utn.frc.backend.tpi.pruebas.domain.dto.VehiculoDTO;
import utn.frc.backend.tpi.pruebas.domain.entities.Modelo;
import utn.frc.backend.tpi.pruebas.domain.entities.Posicion;
import utn.frc.backend.tpi.pruebas.domain.entities.Prueba;
import utn.frc.backend.tpi.pruebas.domain.entities.Vehiculo;
import utn.frc.backend.tpi.pruebas.repositories.ModeloRepository;
import utn.frc.backend.tpi.pruebas.repositories.PosicionRepository;
import utn.frc.backend.tpi.pruebas.repositories.PruebaRepository;
import utn.frc.backend.tpi.pruebas.repositories.VehiculoRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class VehiculoService {
    private final VehiculoRepository vehiculoRepository;
    private final ModeloRepository modeloRepository;
    private final PruebaRepository pruebaRepository;
    private final PosicionRepository posicionRepository;
    private final ModelMapper modelMapper;
    @Autowired
    public VehiculoService(VehiculoRepository vehiculoRepository,
                           ModeloRepository modeloRepository,
                           PruebaRepository pruebaRepository,
                           PosicionRepository posicionRepository,
                           ModelMapper modelMapper) {
        this.vehiculoRepository = vehiculoRepository;
        this.modeloRepository = modeloRepository;
        this.pruebaRepository = pruebaRepository;
        this.posicionRepository = posicionRepository;
        this.modelMapper = modelMapper;
    }
    public List<VehiculoDTO> getAllVehiculos(){
        List<Vehiculo> vehiculos = vehiculoRepository.findAll();
        List<VehiculoDTO> vehiculoDTOs = new ArrayList<>();

        for (Vehiculo vehiculo : vehiculos) {
            VehiculoDTO vehiculoDTO = modelMapper.map(vehiculo, VehiculoDTO.class);
            vehiculoDTOs.add(vehiculoDTO);
        }
        return vehiculoDTOs;
    }
    public VehiculoDTO createVehiculo(VehiculoDTO vehiculoDTO) {
        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPATENTE(vehiculoDTO.getPatente());
        Modelo modelo = modeloRepository.findById(vehiculoDTO.getIdModelo())
                .orElseThrow(() -> new RuntimeException("Modelo no encontrado"));
        vehiculo.setModelo(modelo);
        if (vehiculoDTO.getIdPruebas() != null) {
            List<Prueba> pruebas = pruebaRepository.findAllById(vehiculoDTO.getIdPruebas());
            vehiculo.setPruebas(pruebas);
        }
        if (vehiculoDTO.getIdPosiciones() != null) {
            List<Posicion> posiciones = posicionRepository.findAllById(vehiculoDTO.getIdPosiciones());
            vehiculo.setPosiciones(posiciones);
        }
        VehiculoDTO responseDTO = modelMapper.map(vehiculo, VehiculoDTO.class);
        return responseDTO;
    }
    public void deleteVehiculo(Long id) {
        if (!vehiculoRepository.existsById(id)) {
            throw new EntityNotFoundException("Vehiculo no encontrado con el id: " + id);
        }
        vehiculoRepository.deleteById(id);
    }
}
