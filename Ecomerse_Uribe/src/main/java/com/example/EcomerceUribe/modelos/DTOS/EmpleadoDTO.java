package com.example.EcomerceUribe.modelos.DTOS;

import com.example.EcomerceUribe.ayudas.Cargos;
import com.example.EcomerceUribe.ayudas.Sedes;
import lombok.Data;

@Data
public class EmpleadoDTO {

    private Integer id;
    private Cargos cargo;
    private Integer salario;
    private Sedes sede;
}