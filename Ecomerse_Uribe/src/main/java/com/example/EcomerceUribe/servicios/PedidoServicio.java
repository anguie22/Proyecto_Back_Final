package com.example.EcomerceUribe.servicios;

import com.example.EcomerceUribe.modelos.DTOS.PedidoDTO;
import com.example.EcomerceUribe.modelos.Pedido;
import com.example.EcomerceUribe.modelos.mapas.IPedidoMapa;
import com.example.EcomerceUribe.repositorios.IPedidoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoServicio {

    @Autowired
    private IPedidoRepositorio repositorio;

    @Autowired
    private IPedidoMapa mapa;

    public PedidoDTO guardarPedido(Pedido datosPedido) {

        if (datosPedido.getMontoTotal() == null || datosPedido.getMontoTotal() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El monto total del pedido debe ser mayor o igual a 0"
            );
        }

        if (datosPedido.getCostoEnvio() == null || datosPedido.getCostoEnvio() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El costo de envío debe ser mayor o igual a 0"
            );
        }

        LocalDate creacion = datosPedido.getFechaCreacion();
        LocalDate entrega = datosPedido.getFechaEntrega();

        if (creacion == null || entrega == null || entrega.isBefore(creacion)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La fecha de entrega no puede ser anterior a la fecha de creación"
            );
        }

        Pedido pedidoGuardado = repositorio.save(datosPedido);
        if (pedidoGuardado == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al guardar el pedido en la base de datos"
            );
        }

        return mapa.pedidoAPedidoDTO(pedidoGuardado);
    }

    public List<PedidoDTO> buscarTodosLosPedidos() {
        List<Pedido> pedidos = repositorio.findAll();
        return mapa.listaPedidoAListaPedidoDTO(pedidos);
    }

    public PedidoDTO buscarPedidoPorId(Integer id) {
        Optional<Pedido> pedido = repositorio.findById(id);
        if (!pedido.isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró ningún pedido con el id " + id + " suministrado"
            );
        }
        return mapa.pedidoAPedidoDTO(pedido.get());
    }

    public void eliminarPedido(Integer id) {
        Optional<Pedido> pedido = repositorio.findById(id);
        if (!pedido.isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró ningún pedido con el id " + id + " suministrado"
            );
        }

        try {
            repositorio.delete(pedido.get());
        } catch (Exception error) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "No se pudo eliminar el pedido, " + error.getMessage()
            );
        }
    }

    public PedidoDTO actualizarPedido(Integer id, Pedido datosActualizados) {
        Optional<Pedido> pedidoBuscado = repositorio.findById(id);
        if (!pedidoBuscado.isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró ningún pedido con el id " + id + " suministrado"
            );
        }

        Pedido pedidoEncontrado = pedidoBuscado.get();

        pedidoEncontrado.setMontoTotal(datosActualizados.getMontoTotal());
        pedidoEncontrado.setCostoEnvio(datosActualizados.getCostoEnvio());
        pedidoEncontrado.setFechaCreacion(datosActualizados.getFechaCreacion());
        pedidoEncontrado.setFechaEntrega(datosActualizados.getFechaEntrega());

        Pedido pedidoActualizado = repositorio.save(pedidoEncontrado);
        if (pedidoActualizado == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al actualizar el pedido en la base de datos, intenta nuevamente"
            );
        }

        return mapa.pedidoAPedidoDTO(pedidoActualizado);
    }
}
