package utn.frc.backend.tpi.pruebas.services;

import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import utn.frc.backend.tpi.pruebas.domain.dto.MarcaDTO;
import utn.frc.backend.tpi.pruebas.domain.entities.Marca;
import utn.frc.backend.tpi.pruebas.repositories.MarcaRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class MarcaService {
    private final MarcaRepository marcaRepository;
    private final ModelMapper modelMapper;
    @Autowired
    private MarcaService(MarcaRepository marcaRepository, ModelMapper modelMapper) {
        this.marcaRepository = marcaRepository;
        this.modelMapper = modelMapper;
    }
    public List<MarcaDTO> getAllMarcas() {
        List<Marca> marcas = marcaRepository.findAll();
        List<MarcaDTO> marcaDTOs = new ArrayList<>();

        for (Marca marca : marcas) {
            MarcaDTO marcaDTO= modelMapper.map(marca, MarcaDTO.class);
            marcaDTOs.add(marcaDTO);
        }
        return marcaDTOs;
    }
    public MarcaDTO createMarca(MarcaDTO marcaDTO) {
        Marca marca = modelMapper.map(marcaDTO, Marca.class);
        Marca marcaGuardada = marcaRepository.save(marca);
        MarcaDTO marcaDTOResponse = modelMapper.map(marcaGuardada, MarcaDTO.class);
        return marcaDTOResponse;
    }
    public void deleteMarca(Long id) {
        if (!marcaRepository.existsById(id)) {
            throw new EntityNotFoundException("Marca no encontrada con el id: " + id);
        }
        marcaRepository.deleteById(id);
    }
}
