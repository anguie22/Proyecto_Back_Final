package com.example.EcomerceUribe.modelos.DTOS;

import com.example.EcomerceUribe.ayudas.Categoria;
import lombok.Data;

@Data
public class ProductoDTO {

    private Integer id;
    private String nombre;
    private String fotografia;
    private String descripcion;
    private Categoria categoria;
    private Integer precioUnitario;
    private String marca;
    private boolean aplicaDescuento;
}