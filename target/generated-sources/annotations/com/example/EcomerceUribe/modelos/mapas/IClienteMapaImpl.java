package com.example.EcomerceUribe.modelos.mapas;

import com.example.EcomerceUribe.modelos.Cliente;
import com.example.EcomerceUribe.modelos.DTOS.ClienteDTO;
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
public class IClienteMapaImpl implements IClienteMapa {

    @Override
    public ClienteDTO clienteAClienteDTO(Cliente cliente) {
        if ( cliente == null ) {
            return null;
        }

        ClienteDTO clienteDTO = new ClienteDTO();

        clienteDTO.setDireccion( cliente.getDireccion() );
        clienteDTO.setCalificacion( cliente.getCalificacion() );
        clienteDTO.setReferenciaPago( cliente.getReferenciaPago() );
        clienteDTO.setDepartamento( cliente.getDepartamento() );
        clienteDTO.setCiudad( cliente.getCiudad() );
        clienteDTO.setId( cliente.getId() );

        return clienteDTO;
    }

    @Override
    public Cliente clienteDTOACliente(ClienteDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Cliente cliente = new Cliente();

        cliente.setDireccion( dto.getDireccion() );
        cliente.setCalificacion( dto.getCalificacion() );
        cliente.setReferenciaPago( dto.getReferenciaPago() );
        cliente.setDepartamento( dto.getDepartamento() );
        cliente.setCiudad( dto.getCiudad() );
        cliente.setId( dto.getId() );

        return cliente;
    }

    @Override
    public List<ClienteDTO> listaClienteAListaClienteDTO(List<Cliente> clientes) {
        if ( clientes == null ) {
            return null;
        }

        List<ClienteDTO> list = new ArrayList<ClienteDTO>( clientes.size() );
        for ( Cliente cliente : clientes ) {
            list.add( clienteAClienteDTO( cliente ) );
        }

        return list;
    }

    @Override
    public List<Cliente> listaClienteDTOAListaCliente(List<ClienteDTO> clientesDTO) {
        if ( clientesDTO == null ) {
            return null;
        }

        List<Cliente> list = new ArrayList<Cliente>( clientesDTO.size() );
        for ( ClienteDTO clienteDTO : clientesDTO ) {
            list.add( clienteDTOACliente( clienteDTO ) );
        }

        return list;
    }
}
