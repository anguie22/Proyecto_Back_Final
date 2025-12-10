package com.example.EcomerceUribe.servicios;

import com.example.EcomerceUribe.modelos.DTOS.EmpleadoDTO;
import com.example.EcomerceUribe.modelos.Empleado;
import com.example.EcomerceUribe.modelos.mapas.IEmpleadoMapa;
import com.example.EcomerceUribe.repositorios.IEmpleadoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoServicio {

    @Autowired
    private IEmpleadoRepositorio repositorio;

    @Autowired
    private IEmpleadoMapa mapa;

    public EmpleadoDTO guardarEmpleado(Empleado datosEmpleado) {

        if (datosEmpleado.getCargo() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El cargo del empleado es obligatorio"
            );
        }

        if (datosEmpleado.getSede() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La sede del empleado es obligatoria"
            );
        }

        if (datosEmpleado.getSalario() == null || datosEmpleado.getSalario() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El salario del empleado debe ser mayor a 0"
            );
        }

        Empleado empleadoGuardado = repositorio.save(datosEmpleado);
        if (empleadoGuardado == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al guardar el empleado en la base de datos"
            );
        }

        return mapa.empleadoAEmpleadoDTO(empleadoGuardado);
    }

    public List<EmpleadoDTO> buscarTodosLosEmpleados() {
        List<Empleado> empleados = repositorio.findAll();
        return mapa.listaEmpleadoAListaEmpleadoDTO(empleados);
    }

    public EmpleadoDTO buscarEmpleadoPorId(Integer id) {
        Optional<Empleado> empleado = repositorio.findById(id);
        if (!empleado.isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró ningún empleado con el id " + id + " suministrado"
            );
        }
        return mapa.empleadoAEmpleadoDTO(empleado.get());
    }

    public void eliminarEmpleado(Integer id) {
        Optional<Empleado> empleado = repositorio.findById(id);
        if (!empleado.isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró ningún empleado con el id " + id + " suministrado"
            );
        }

        try {
            repositorio.delete(empleado.get());
        } catch (Exception error) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "No se pudo eliminar el empleado, " + error.getMessage()
            );
        }
    }

    public EmpleadoDTO actualizarEmpleado(Integer id, Empleado datosActualizados) {
        Optional<Empleado> empleadoBuscado = repositorio.findById(id);
        if (!empleadoBuscado.isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró ningún empleado con el id " + id + " suministrado"
            );
        }

        Empleado empleadoEncontrado = empleadoBuscado.get();

        empleadoEncontrado.setCargo(datosActualizados.getCargo());
        empleadoEncontrado.setSalario(datosActualizados.getSalario());
        empleadoEncontrado.setSede(datosActualizados.getSede());

        Empleado empleadoActualizado = repositorio.save(empleadoEncontrado);
        if (empleadoActualizado == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al actualizar el empleado en la base de datos, intenta nuevamente"
            );
        }

        return mapa.empleadoAEmpleadoDTO(empleadoActualizado);
    }
}
