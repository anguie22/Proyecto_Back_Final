package com.example.EcomerceUribe.servicios;

import com.example.EcomerceUribe.modelos.DTOS.ClienteDTO;
import com.example.EcomerceUribe.modelos.Cliente;
import com.example.EcomerceUribe.modelos.mapas.IClienteMapa;
import com.example.EcomerceUribe.repositorios.IClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServicio {

    @Autowired
    private IClienteRepositorio repositorio;

    @Autowired
    private IClienteMapa mapa;

    public ClienteDTO guardarCliente(Cliente datosCliente) {

        if (repositorio.findByReferenciaPago(datosCliente.getReferenciaPago()).isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Ya existe un cliente con la referencia de pago ingresada"
            );
        }

        if (datosCliente.getDireccion() == null || datosCliente.getDireccion().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La dirección del cliente es obligatoria"
            );
        }

        if (datosCliente.getCiudad() == null || datosCliente.getCiudad().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La ciudad del cliente es obligatoria"
            );
        }

        if (datosCliente.getCalificacion() == null || datosCliente.getCalificacion() < 0 || datosCliente.getCalificacion() > 5) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La calificación debe estar entre 0 y 5"
            );
        }

        Cliente clienteGuardado = repositorio.save(datosCliente);
        if (clienteGuardado == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al guardar el cliente en la base de datos"
            );
        }

        return mapa.clienteAClienteDTO(clienteGuardado);
    }

    public List<ClienteDTO> buscarTodosLosClientes() {
        List<Cliente> clientes = repositorio.findAll();
        return mapa.listaClienteAListaClienteDTO(clientes);
    }

    public ClienteDTO buscarClientePorId(Integer id) {
        Optional<Cliente> cliente = repositorio.findById(id);
        if (!cliente.isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró ningún cliente con el id " + id + " suministrado"
            );
        }
        return mapa.clienteAClienteDTO(cliente.get());
    }

    public void eliminarCliente(Integer id) {
        Optional<Cliente> cliente = repositorio.findById(id);
        if (!cliente.isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró ningún cliente con el id " + id + " suministrado"
            );
        }

        try {
            repositorio.delete(cliente.get());
        } catch (Exception error) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "No se pudo eliminar el cliente, " + error.getMessage()
            );
        }
    }

    public ClienteDTO actualizarCliente(Integer id, Cliente datosActualizados) {
        Optional<Cliente> clienteBuscado = repositorio.findById(id);
        if (!clienteBuscado.isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró ningún cliente con el id " + id + " suministrado"
            );
        }

        Cliente clienteEncontrado = clienteBuscado.get();

        clienteEncontrado.setDireccion(datosActualizados.getDireccion());
        clienteEncontrado.setCiudad(datosActualizados.getCiudad());
        clienteEncontrado.setCalificacion(datosActualizados.getCalificacion());
        clienteEncontrado.setDepartamento(datosActualizados.getDepartamento());

        Cliente clienteActualizado = repositorio.save(clienteEncontrado);
        if (clienteActualizado == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al actualizar el cliente en la base de datos, intenta nuevamente"
            );
        }

        return mapa.clienteAClienteDTO(clienteActualizado);
    }
}
