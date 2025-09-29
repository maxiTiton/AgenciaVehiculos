package utn.frc.backend.tpi.pruebas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utn.frc.backend.tpi.pruebas.domain.dto.InteresadoDTO;
import utn.frc.backend.tpi.pruebas.services.InteresadoService;

import java.util.List;

@RestController
@RequestMapping("/api/interesados")
public class InteresadoController {
    @Autowired
    private InteresadoService interesadoService;
    @GetMapping
    public List<InteresadoDTO> getAllInteresados(){return interesadoService.getAllInteresados();}
    @PostMapping
    public InteresadoDTO createInteresado(@RequestBody InteresadoDTO interesado){return interesadoService.createInteresado(interesado);}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePosicion(@PathVariable Long id) {
        interesadoService.deleteInteresado(id);
        return ResponseEntity.ok("Interesado eliminado correctamente");
    }
    @PutMapping("/{id}")
    public ResponseEntity<InteresadoDTO> putInteresado(@PathVariable Long id, @RequestBody InteresadoDTO interesadoDTO) {
        InteresadoDTO updatedInteresado = interesadoService.updateInteresado(id, interesadoDTO);
        if (updatedInteresado == null) {
            return ResponseEntity.notFound().build();  // Si no se encuentra el interesado
        }
        return ResponseEntity.ok(updatedInteresado);
    }
}
