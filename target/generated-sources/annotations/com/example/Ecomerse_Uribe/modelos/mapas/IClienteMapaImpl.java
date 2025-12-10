package com.example.EcomerceUribe.modelos.mapas;

import com.example.EcomerceUribe.modelos.Cliente;
import com.example.EcomerceUribe.modelos.DTOS.ClienteDTO;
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
public class IClienteMapaImpl implements IClienteMapa {

    @Override
    public ClienteDTO convertir_cliente_a_clientedto(Cliente cliente) {
        if ( cliente == null ) {
            return null;
        }

        ClienteDTO clienteDTO = new ClienteDTO();

        clienteDTO.setId( cliente.getId() );
        clienteDTO.setDireccion( cliente.getDireccion() );
        clienteDTO.setCalificacion( cliente.getCalificacion() );
        clienteDTO.setReferenciaPago( cliente.getReferenciaPago() );
        clienteDTO.setDepartamento( cliente.getDepartamento() );
        clienteDTO.setCiudad( cliente.getCiudad() );

        return clienteDTO;
    }

    @Override
    public List<ClienteDTO> convertir_lista_cliente_a_listaclientedto(List<Cliente> clientes) {
        if ( clientes == null ) {
            return null;
        }

        List<ClienteDTO> list = new ArrayList<ClienteDTO>( clientes.size() );
        for ( Cliente cliente : clientes ) {
            list.add( convertir_cliente_a_clientedto( cliente ) );
        }

        return list;
    }
}
