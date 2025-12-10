package com.example.EcomerceUribe.modelos.mapas;

import com.example.EcomerceUribe.modelos.DTOS.PedidoDTO;
import com.example.EcomerceUribe.modelos.Pedido;
import org.mapstruct.Mapper;

import java.util.List;


@Mapper(componentModel = "spring")
public interface IPedidoMapa {

    PedidoDTO pedidoAPedidoDTO(Pedido pedido);

    Pedido pedidoDTOAPedido(PedidoDTO dto);

    List<PedidoDTO> listaPedidoAListaPedidoDTO(List<Pedido> pedidos);

    List<Pedido> listaPedidoDTOAListaPedido(List<PedidoDTO> pedidosDTO);
}