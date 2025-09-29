package utn.frc.backend.tpi.pruebas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utn.frc.backend.tpi.pruebas.domain.dto.ErrorDTO;
import utn.frc.backend.tpi.pruebas.domain.dto.PruebaDTO;
import utn.frc.backend.tpi.pruebas.services.PruebaService;

import java.util.List;

@RestController
@RequestMapping("/api/pruebas")
public class PruebaController {

    @Autowired
    private PruebaService pruebaService;

    @GetMapping
    public List<PruebaDTO> getAllPruebas() {
        return pruebaService.getAllPruebas();
    }

    @GetMapping("/{id}")
    public PruebaDTO getPruebaById(@PathVariable Long id) {
        return pruebaService.getPruebaById(id);
    }
    @PostMapping(consumes = "application/json", produces = "application/json")
    public ResponseEntity<?> addPrueba(@RequestBody PruebaDTO pruebaDTO) {
        try {
            PruebaDTO pruebaGuardada = pruebaService.addPrueba(pruebaDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(pruebaGuardada);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorDTO(e.getMessage()));
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMarca(@PathVariable Long id) {
        pruebaService.deletePrueba(id);
        return ResponseEntity.ok("Prueba eliminada correctamente");
    }
    @GetMapping("/en-curso")
    public ResponseEntity<List<PruebaDTO>> getPruebasEnCurso() {
        List<PruebaDTO> pruebasEnCurso = pruebaService.getPruebasEnCurso();
        return ResponseEntity.ok(pruebasEnCurso);
    }
    @PutMapping("/finalizar/{id}")
    public ResponseEntity<?> finalizarPrueba(@PathVariable Long id, @RequestBody String comentarioFinal) {
        try {
            PruebaDTO pruebaFinalizada = pruebaService.finalizarPrueba(id, comentarioFinal);
            return ResponseEntity.status(HttpStatus.OK).body(pruebaFinalizada);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorDTO(e.getMessage()));
        }
    }
}