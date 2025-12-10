package com.example.EcomerceUribe.modelos.mapas;

import com.example.EcomerceUribe.modelos.DTOS.EmpleadoDTO;
import com.example.EcomerceUribe.modelos.Empleado;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IEmpleadoMapa {

    EmpleadoDTO empleadoAEmpleadoDTO(Empleado empleado);

    Empleado empleadoDTOAEmpleado(EmpleadoDTO dto);

    List<EmpleadoDTO> listaEmpleadoAListaEmpleadoDTO(List<Empleado> empleados);

    List<Empleado> listaEmpleadoDTOAListaEmpleado(List<EmpleadoDTO> empleadosDTO);
}
