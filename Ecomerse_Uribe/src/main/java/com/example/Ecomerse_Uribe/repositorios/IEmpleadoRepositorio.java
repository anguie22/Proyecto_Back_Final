package com.example.Ecomerse_Uribe.repositorios;

import com.example.Ecomerse_Uribe.modelos.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IEmpleadoRepositorio extends JpaRepository<Empleado, Integer> {
    Optional<Empleado> findByUsuarioId(Integer usuarioId);
}
