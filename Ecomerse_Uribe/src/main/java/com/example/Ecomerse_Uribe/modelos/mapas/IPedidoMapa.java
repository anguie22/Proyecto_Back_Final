package com.example.Ecomerse_Uribe.modelos.mapas;


import com.example.Ecomerse_Uribe.modelos.DTOS.ProductoDTO;
import com.example.Ecomerse_Uribe.modelos.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {IProductoMapa.class})
public interface IPedidoMapa {
    @Mapping(source = "pedido.id", target = "pedidoId")
    ProductoDTO convertir_producto_a_productodto(Producto producto);

    List<ProductoDTO> convertir_lista_producto_a_listaproductodto(List<Producto> productos);

}
