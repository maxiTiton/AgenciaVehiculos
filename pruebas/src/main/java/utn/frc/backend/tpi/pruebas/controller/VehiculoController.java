package utn.frc.backend.tpi.pruebas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utn.frc.backend.tpi.pruebas.domain.dto.VehiculoDTO;
import utn.frc.backend.tpi.pruebas.services.VehiculoService;

import java.util.List;

@RestController
@RequestMapping ("/api/vehiculos")
public class VehiculoController {
    @Autowired
    private VehiculoService vehiculoService;
    @GetMapping
    public List<VehiculoDTO> getAllVehiculo(){return vehiculoService.getAllVehiculos();}
    @PostMapping
    public VehiculoDTO createVehicle(@RequestBody VehiculoDTO vehiculo) {return vehiculoService.createVehiculo(vehiculo);}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePosicion(@PathVariable Long id) {
        vehiculoService.deleteVehiculo(id);
        return ResponseEntity.ok("Vehiculo eliminado correctamente");
    }
}
