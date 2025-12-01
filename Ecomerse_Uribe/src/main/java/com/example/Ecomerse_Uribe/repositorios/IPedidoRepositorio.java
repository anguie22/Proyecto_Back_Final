package com.example.Ecomerse_Uribe.repositorios;

import com.example.Ecomerse_Uribe.modelos.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IPedidoRepositorio  extends JpaRepository<Pedido, Integer> {
    List<Pedido> findByClienteId(Integer clienteId);

}
