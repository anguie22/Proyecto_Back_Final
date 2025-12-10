package com.example.EcomerceUribe.modelos.DTOS;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PedidoDTO {

    private Integer id;
    private Integer montoTotal;
    private LocalDate fechaCreacion;
    private LocalDate fechaEntrega;
    private Integer costoEnvio;
}