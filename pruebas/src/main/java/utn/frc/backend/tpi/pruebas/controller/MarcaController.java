package utn.frc.backend.tpi.pruebas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utn.frc.backend.tpi.pruebas.domain.dto.MarcaDTO;
import utn.frc.backend.tpi.pruebas.services.MarcaService;

import java.util.List;

@RestController
@RequestMapping("/api/marcas")
public class MarcaController {
    @Autowired
    private MarcaService marcaService;
    @GetMapping
    public List<MarcaDTO> getAllMarcas(){return marcaService.getAllMarcas();}
    @PostMapping
    public MarcaDTO createMarca(@RequestBody MarcaDTO marcaDTO){return marcaService.createMarca(marcaDTO);}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMarca(@PathVariable Long id) {
        marcaService.deleteMarca(id);
        return ResponseEntity.ok("Marca eliminada correctamente");
    }

}
