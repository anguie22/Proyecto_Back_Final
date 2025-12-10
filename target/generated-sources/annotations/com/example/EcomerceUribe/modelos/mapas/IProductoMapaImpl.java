package com.example.EcomerceUribe.modelos.mapas;

import com.example.EcomerceUribe.modelos.DTOS.ProductoDTO;
import com.example.EcomerceUribe.modelos.Producto;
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
public class IProductoMapaImpl implements IProductoMapa {

    @Override
    public ProductoDTO productoAProductoDTO(Producto producto) {
        if ( producto == null ) {
            return null;
        }

        ProductoDTO productoDTO = new ProductoDTO();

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
    public Producto productoDTOAProducto(ProductoDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Producto producto = new Producto();

        producto.setId( dto.getId() );
        producto.setNombre( dto.getNombre() );
        producto.setFotografia( dto.getFotografia() );
        producto.setDescripcion( dto.getDescripcion() );
        producto.setCategoria( dto.getCategoria() );
        producto.setPrecioUnitario( dto.getPrecioUnitario() );
        producto.setMarca( dto.getMarca() );
        producto.setAplicaDescuento( dto.isAplicaDescuento() );

        return producto;
    }

    @Override
    public List<ProductoDTO> listaProductoAListaProductoDTO(List<Producto> productos) {
        if ( productos == null ) {
            return null;
        }

        List<ProductoDTO> list = new ArrayList<ProductoDTO>( productos.size() );
        for ( Producto producto : productos ) {
            list.add( productoAProductoDTO( producto ) );
        }

        return list;
    }

    @Override
    public List<Producto> listaProductoDTOAListaProducto(List<ProductoDTO> productosDTO) {
        if ( productosDTO == null ) {
            return null;
        }

        List<Producto> list = new ArrayList<Producto>( productosDTO.size() );
        for ( ProductoDTO productoDTO : productosDTO ) {
            list.add( productoDTOAProducto( productoDTO ) );
        }

        return list;
    }
}
