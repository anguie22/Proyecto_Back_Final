package com.example.EcomerceUribe.modelos.mapas;

import com.example.EcomerceUribe.modelos.DTOS.ProductoDTO;
import com.example.EcomerceUribe.modelos.Producto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IProductoMapa {

    ProductoDTO productoAProductoDTO(Producto producto);

    Producto productoDTOAProducto(ProductoDTO dto);

    List<ProductoDTO> listaProductoAListaProductoDTO(List<Producto> productos);

    List<Producto> listaProductoDTOAListaProducto(List<ProductoDTO> productosDTO);

}