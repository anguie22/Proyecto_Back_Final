package com.example.Ecomerse_Uribe.repositorios;

import com.example.Ecomerse_Uribe.modelos.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IProductoRepositorio extends JpaRepository<Producto, Integer> {
    List<Producto> findByPedidoId(Integer pedidoId);
}
