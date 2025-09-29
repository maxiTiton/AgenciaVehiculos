package utn.frc.backend.tpi.pruebas.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import utn.frc.backend.tpi.pruebas.domain.dto.EmpleadoDTO;
import utn.frc.backend.tpi.pruebas.domain.entities.Empleado;

@Mapper(componentModel = "spring")
public interface EmpleadoMapper {

    EmpleadoMapper INSTANCE = Mappers.getMapper(EmpleadoMapper.class);

    @Mapping(source = "nombreEmpleado", target = "NOMBRE_EMPLEADO")
    @Mapping(source = "apellidoEmpleado", target = "APELLIDO_EMPLEADO")
    @Mapping(source = "telefonoEmpleado", target = "TELEFONO_EMPLEADO")
    Empleado toEmpleado(EmpleadoDTO empleadoDTO);

    @Mapping(source = "NOMBRE_EMPLEADO", target = "nombreEmpleado")
    @Mapping(source = "APELLIDO_EMPLEADO", target = "apellidoEmpleado")
    @Mapping(source = "TELEFONO_EMPLEADO", target = "telefonoEmpleado")
    EmpleadoDTO toEmpleadoDTO(Empleado empleado);
}