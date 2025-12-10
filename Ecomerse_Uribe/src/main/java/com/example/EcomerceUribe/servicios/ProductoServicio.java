package com.example.EcomerceUribe.servicios;

import com.example.EcomerceUribe.modelos.DTOS.ProductoDTO;
import com.example.EcomerceUribe.modelos.Producto;
import com.example.EcomerceUribe.modelos.mapas.IProductoMapa;
import com.example.EcomerceUribe.repositorios.IProductoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServicio {

    @Autowired
    private IProductoRepositorio repositorio;

    @Autowired
    private IProductoMapa mapa;

    public ProductoDTO guardarProducto(Producto datosProducto) {

        if (datosProducto.getFotografia() == null || datosProducto.getFotografia().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La fotografía del producto es obligatoria"
            );
        }

        if (datosProducto.getMarca() == null || datosProducto.getMarca().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La marca del producto es obligatoria"
            );
        }

        if (datosProducto.getCategoria() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La categoría del producto es obligatoria"
            );
        }

        if (datosProducto.getPrecioUnitario() == null || datosProducto.getPrecioUnitario() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El precio unitario debe ser mayor a 0"
            );
        }

        Producto productoGuardado = repositorio.save(datosProducto);
        if (productoGuardado == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al guardar el producto en la base de datos"
            );
        }

        return mapa.productoAProductoDTO(productoGuardado);
    }

    public List<ProductoDTO> buscarTodosLosProductos() {
        List<Producto> productos = repositorio.findAll();
        return mapa.listaProductoAListaProductoDTO(productos);
    }

    public ProductoDTO buscarProductoPorId(Integer id) {
        Optional<Producto> producto = repositorio.findById(id);
        if (!producto.isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró ningún producto con el id " + id + " suministrado"
            );
        }
        return mapa.productoAProductoDTO(producto.get());
    }

    public void eliminarProducto(Integer id) {
        Optional<Producto> producto = repositorio.findById(id);
        if (!producto.isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró ningún producto con el id " + id + " suministrado"
            );
        }

        try {
            repositorio.delete(producto.get());
        } catch (Exception error) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "No se pudo eliminar el producto, " + error.getMessage()
            );
        }
    }

    public ProductoDTO actualizarProducto(Integer id, Producto datosActualizados) {
        Optional<Producto> productoBuscado = repositorio.findById(id);
        if (!productoBuscado.isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró ningún producto con el id " + id + " suministrado"
            );
        }

        Producto productoEncontrado = productoBuscado.get();

        productoEncontrado.setFotografia(datosActualizados.getFotografia());
        productoEncontrado.setDescripcion(datosActualizados.getDescripcion());
        productoEncontrado.setCategoria(datosActualizados.getCategoria());
        productoEncontrado.setPrecioUnitario(datosActualizados.getPrecioUnitario());
        productoEncontrado.setMarca(datosActualizados.getMarca());
        productoEncontrado.setAplicaDescuento(datosActualizados.isAplicaDescuento());

        Producto productoActualizado = repositorio.save(productoEncontrado);
        if (productoActualizado == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al actualizar el producto en la base de datos, intenta nuevamente"
            );
        }

        return mapa.productoAProductoDTO(productoActualizado);
    }
}