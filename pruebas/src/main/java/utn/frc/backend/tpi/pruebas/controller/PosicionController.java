package utn.frc.backend.tpi.pruebas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utn.frc.backend.tpi.pruebas.domain.dto.PosicionDTO;
import utn.frc.backend.tpi.pruebas.services.PosicionService;

import java.util.List;

@RestController
@RequestMapping("/api/posiciones")
public class PosicionController {
    @Autowired
    private PosicionService posicionService;

    @GetMapping
    public List<PosicionDTO> getAllPosicion() {
        return posicionService.getAllPosicion();
    }

    @PostMapping
    public PosicionDTO createPosicion(@RequestBody PosicionDTO posicion) {
        return posicionService.createPosicion(posicion);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePosicion(@PathVariable Long id) {
        posicionService.deletePosicion(id);
        return ResponseEntity.ok("Posicion eliminada correctamente");
    }
}

