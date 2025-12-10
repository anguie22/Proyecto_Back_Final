package com.example.EcomerceUribe.modelos.mapas;

import com.example.EcomerceUribe.modelos.DTOS.EmpleadoDTO;
import com.example.EcomerceUribe.modelos.Empleado;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-09T23:29:28-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class IEmpleadoMapaImpl implements IEmpleadoMapa {

    @Override
    public EmpleadoDTO empleadoAEmpleadoDTO(Empleado empleado) {
        if ( empleado == null ) {
            return null;
        }

        EmpleadoDTO empleadoDTO = new EmpleadoDTO();

        empleadoDTO.setId( empleado.getId() );
        empleadoDTO.setCargo( empleado.getCargo() );
        empleadoDTO.setSalario( empleado.getSalario() );
        empleadoDTO.setSede( empleado.getSede() );

        return empleadoDTO;
    }

    @Override
    public Empleado empleadoDTOAEmpleado(EmpleadoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Empleado empleado = new Empleado();

        empleado.setId( dto.getId() );
        empleado.setCargo( dto.getCargo() );
        empleado.setSalario( dto.getSalario() );
        empleado.setSede( dto.getSede() );

        return empleado;
    }

    @Override
    public List<EmpleadoDTO> listaEmpleadoAListaEmpleadoDTO(List<Empleado> empleados) {
        if ( empleados == null ) {
            return null;
        }

        List<EmpleadoDTO> list = new ArrayList<EmpleadoDTO>( empleados.size() );
        for ( Empleado empleado : empleados ) {
            list.add( empleadoAEmpleadoDTO( empleado ) );
        }

        return list;
    }

    @Override
    public List<Empleado> listaEmpleadoDTOAListaEmpleado(List<EmpleadoDTO> empleadosDTO) {
        if ( empleadosDTO == null ) {
            return null;
        }

        List<Empleado> list = new ArrayList<Empleado>( empleadosDTO.size() );
        for ( EmpleadoDTO empleadoDTO : empleadosDTO ) {
            list.add( empleadoDTOAEmpleado( empleadoDTO ) );
        }

        return list;
    }
}
