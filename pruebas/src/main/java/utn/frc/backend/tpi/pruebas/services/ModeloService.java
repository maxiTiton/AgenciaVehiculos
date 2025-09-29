package utn.frc.backend.tpi.pruebas.services;

import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import utn.frc.backend.tpi.pruebas.domain.dto.ModeloDTO;
import utn.frc.backend.tpi.pruebas.domain.entities.Marca;
import utn.frc.backend.tpi.pruebas.domain.entities.Modelo;
import utn.frc.backend.tpi.pruebas.repositories.MarcaRepository;
import utn.frc.backend.tpi.pruebas.repositories.ModeloRepository;
import utn.frc.backend.tpi.pruebas.repositories.VehiculoRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class ModeloService {
    private final ModeloRepository modeloRepository;
    private final ModelMapper modelMapper;
    private final MarcaRepository marcaRepository;
    private final VehiculoRepository vehiculoRepository;
    @Autowired
    public ModeloService(ModeloRepository modeloRepository, ModelMapper modelMapper, MarcaRepository marcaRepository,VehiculoRepository vehiculoRepository) {
        this.modeloRepository = modeloRepository;
        this.modelMapper = modelMapper;
        this.marcaRepository = marcaRepository;
        this.vehiculoRepository = vehiculoRepository;
    }
    public List<ModeloDTO> getAllModelo() {
        List<Modelo> modelos = modeloRepository.findAll();
        List<ModeloDTO> modeloDTOs = new ArrayList<>();

        for (Modelo modelo : modelos) {
            ModeloDTO modeloDTO = modelMapper.map(modelo, ModeloDTO.class);
            modeloDTOs.add(modeloDTO);
        }

        return modeloDTOs;
    }
    public ModeloDTO createModelo(ModeloDTO modeloDTO) {
        Marca marca = marcaRepository.findById(modeloDTO.getIdMarca())
                .orElseThrow(() -> new RuntimeException("Marca no encontrada"));
        Modelo modelo = new Modelo();
        modelo.setMarca(marca);
        modelo.setDescripcion(modeloDTO.getDescripcion());
        Modelo modeloGuardado = modeloRepository.save(modelo);
        ModeloDTO modeloDTOResponse = new ModeloDTO();
        modeloDTOResponse.setIdModelo(modeloGuardado.getId());
        modeloDTOResponse.setIdMarca(modeloGuardado.getMarca().getID());
        modeloDTOResponse.setDescripcion(modeloGuardado.getDescripcion());

        return modeloDTOResponse;
    }
    public void deleteModelo(Long id) {
        if (!modeloRepository.existsById(id)) {
            throw new EntityNotFoundException("Marca no encontrada con el id: " + id);
        }
        modeloRepository.deleteById(id);
    }
}
