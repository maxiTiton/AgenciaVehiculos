package utn.frc.backend.tpi.pruebas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import utn.frc.backend.tpi.pruebas.domain.dto.EmpleadoDTO;
import utn.frc.backend.tpi.pruebas.services.EmpleadoService;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    @Autowired
    private EmpleadoService empleadoService;
    @GetMapping
    public List<EmpleadoDTO> getAllEmpleados(){
        return empleadoService.getAllEmpleados();
    }
    @PostMapping
    public EmpleadoDTO createEmpleado(@RequestBody EmpleadoDTO empleado){return empleadoService.createEmpleado(empleado);}
}
