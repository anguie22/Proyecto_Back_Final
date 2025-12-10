package com.example.EcomerceUribe.modelos.mapas;

import com.example.EcomerceUribe.modelos.DTOS.ProductoDTO;
import com.example.EcomerceUribe.modelos.Pedido;
import com.example.EcomerceUribe.modelos.Producto;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-04T19:10:43-0500",
    comments = "version: 1.6.2, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class IProductoMapaImpl implements IProductoMapa {

    @Override
    public ProductoDTO convertir_producto_a_productodto(Producto producto) {
        if ( producto == null ) {
            return null;
        }

        ProductoDTO productoDTO = new ProductoDTO();

        productoDTO.setPedidoId( productoPedidoId( producto ) );
        productoDTO.setId( producto.getId() );
        productoDTO.setNombre( producto.getNombre() );
        productoDTO.setFotografia( producto.getFotografia() );
        productoDTO.setDescripcion( producto.getDescripcion() );
        productoDTO.setCategoria( producto.getCategoria() );
        productoDTO.setPrecioUnitario( producto.getPrecioUnitario() );
        productoDTO.setMarca( producto.getMarca() );
        productoDTO.setAplicaDescuento( producto.isAplicaDescuento() );

        return productoDTO;
    }

    @Override
    public List<ProductoDTO> convertir_lista_producto_a_listaproductodto(List<Producto> productos) {
        if ( productos == null ) {
            return null;
        }

        List<ProductoDTO> list = new ArrayList<ProductoDTO>( productos.size() );
        for ( Producto producto : productos ) {
            list.add( convertir_producto_a_productodto( producto ) );
        }

        return list;
    }

    private Integer productoPedidoId(Producto producto) {
        Pedido pedido = producto.getPedido();
        if ( pedido == null ) {
            return null;
        }
        return pedido.getId();
    }
}
