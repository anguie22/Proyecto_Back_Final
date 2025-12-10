package com.example.EcomerceUribe.modelos.DTOS;

import com.example.EcomerceUribe.ayudas.Departamento;
import lombok.Data;

@Data
public class ClienteDTO {
    private Integer id;
    private String direccion;
    private Double calificacion;
    private String referenciaPago;
    private Departamento departamento;
    private String ciudad;
}