package com.example.EcomerceUribe.modelos;

import com.example.EcomerceUribe.ayudas.Departamento;
import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
@Table(name="clientes")
public class Cliente {

    //Integer id
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    //String direccion
    @Column(name="direccion",nullable = false, unique = false, length = 20)
    private String direccion;
    //Double calificacion

    @Column(name="calificacion",nullable = false, unique = false, length = 30)
    private Double calificacion;

    //String refrenciaPago
    @Column(name="referencia_pago",nullable = false, unique = true, length = 30)
    private String referenciaPago;
    //Enum Departamento(32 dptos)
    @Enumerated
    @Column(name = "departamento", nullable = false, unique = false, length = 20)
    private Departamento departamento;
    //String ciudad
    @Column(name = "ciudad", nullable = false, unique = false, length = 20)
    private String ciudad;

    public Cliente() {
    }

    public Cliente(Integer id, String direccion, Double calificacion, String refrenciaPago, Departamento departamento, String ciudad) {
        this.id = id;
        this.direccion = direccion;
        this.calificacion = calificacion;
        this.referenciaPago = refrenciaPago;
        this.departamento = departamento;
        this.ciudad = ciudad;
    }

}