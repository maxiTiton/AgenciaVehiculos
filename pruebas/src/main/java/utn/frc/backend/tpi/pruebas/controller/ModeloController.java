package utn.frc.backend.tpi.pruebas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utn.frc.backend.tpi.pruebas.domain.dto.ModeloDTO;
import utn.frc.backend.tpi.pruebas.services.ModeloService;

import java.util.List;

@RestController
@RequestMapping("/api/modelos")
public class ModeloController {
    @Autowired
    private ModeloService modeloService;
    @GetMapping
    public List<ModeloDTO> getAllModelo(){
        return modeloService.getAllModelo();
    }
    @PostMapping
    public ModeloDTO createModelo(@RequestBody ModeloDTO modelo){return modeloService.createModelo(modelo);}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteModelo(@PathVariable Long id) {
        modeloService.deleteModelo(id);
        return ResponseEntity.ok("Marca eliminada correctamente");
    }
}