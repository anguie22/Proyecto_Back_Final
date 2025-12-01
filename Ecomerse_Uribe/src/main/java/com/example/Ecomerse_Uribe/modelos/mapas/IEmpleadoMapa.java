package com.example.Ecomerse_Uribe.modelos.mapas;

import com.example.Ecomerse_Uribe.modelos.DTOS.EmpleadoDTO;
import com.example.Ecomerse_Uribe.modelos.Empleado;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
@Mapper(componentModel = "spring")

public interface IEmpleadoMapa {
    @Mapping(source = "usuario.id", target = "usuarioId")
    EmpleadoDTO convertirEmpleadoAEmpleadoDto(Empleado empleado);

    List<EmpleadoDTO> convertirListaEmpleadoAListaDto(List<Empleado> empleados);
}
