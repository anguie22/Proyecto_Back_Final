package com.example.EcomerceUribe.modelos.mapas;

import com.example.EcomerceUribe.modelos.DTOS.PedidoDTO;
import com.example.EcomerceUribe.modelos.Pedido;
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
public class IPedidoMapaImpl implements IPedidoMapa {

    @Override
    public PedidoDTO pedidoAPedidoDTO(Pedido pedido) {
        if ( pedido == null ) {
            return null;
        }

        PedidoDTO pedidoDTO = new PedidoDTO();

        pedidoDTO.setId( pedido.getId() );
        pedidoDTO.setMontoTotal( pedido.getMontoTotal() );
        pedidoDTO.setFechaCreacion( pedido.getFechaCreacion() );
        pedidoDTO.setFechaEntrega( pedido.getFechaEntrega() );
        pedidoDTO.setCostoEnvio( pedido.getCostoEnvio() );

        return pedidoDTO;
    }

    @Override
    public Pedido pedidoDTOAPedido(PedidoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Pedido pedido = new Pedido();

        pedido.setId( dto.getId() );
        pedido.setMontoTotal( dto.getMontoTotal() );
        pedido.setFechaCreacion( dto.getFechaCreacion() );
        pedido.setFechaEntrega( dto.getFechaEntrega() );
        pedido.setCostoEnvio( dto.getCostoEnvio() );

        return pedido;
    }

    @Override
    public List<PedidoDTO> listaPedidoAListaPedidoDTO(List<Pedido> pedidos) {
        if ( pedidos == null ) {
            return null;
        }

        List<PedidoDTO> list = new ArrayList<PedidoDTO>( pedidos.size() );
        for ( Pedido pedido : pedidos ) {
            list.add( pedidoAPedidoDTO( pedido ) );
        }

        return list;
    }

    @Override
    public List<Pedido> listaPedidoDTOAListaPedido(List<PedidoDTO> pedidosDTO) {
        if ( pedidosDTO == null ) {
            return null;
        }

        List<Pedido> list = new ArrayList<Pedido>( pedidosDTO.size() );
        for ( PedidoDTO pedidoDTO : pedidosDTO ) {
            list.add( pedidoDTOAPedido( pedidoDTO ) );
        }

        return list;
    }
}
