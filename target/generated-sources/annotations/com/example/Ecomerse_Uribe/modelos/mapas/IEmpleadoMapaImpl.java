package com.example.EcomerceUribe.modelos.mapas;

import com.example.EcomerceUribe.modelos.DTOS.EmpleadoDTO;
import com.example.EcomerceUribe.modelos.Empleado;
import com.example.EcomerceUribe.modelos.Usuario;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-04T19:10:44-0500",
    comments = "version: 1.6.2, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class IEmpleadoMapaImpl implements IEmpleadoMapa {

    @Override
    public EmpleadoDTO convertirEmpleadoAEmpleadoDto(Empleado empleado) {
        if ( empleado == null ) {
            return null;
        }

        EmpleadoDTO empleadoDTO = new EmpleadoDTO();

        empleadoDTO.setUsuarioId( empleadoUsuarioId( empleado ) );
        empleadoDTO.setId( empleado.getId() );
        empleadoDTO.setCargo( empleado.getCargo() );
        empleadoDTO.setSalario( empleado.getSalario() );

        return empleadoDTO;
    }

    @Override
    public List<EmpleadoDTO> convertirListaEmpleadoAListaDto(List<Empleado> empleados) {
        if ( empleados == null ) {
            return null;
        }

        List<EmpleadoDTO> list = new ArrayList<EmpleadoDTO>( empleados.size() );
        for ( Empleado empleado : empleados ) {
            list.add( convertirEmpleadoAEmpleadoDto( empleado ) );
        }

        return list;
    }

    private Integer empleadoUsuarioId(Empleado empleado) {
        Usuario usuario = empleado.getUsuario();
        if ( usuario == null ) {
            return null;
        }
        return usuario.getId();
    }
}
