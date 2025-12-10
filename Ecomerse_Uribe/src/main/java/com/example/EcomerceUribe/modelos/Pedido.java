package com.example.EcomerceUribe.modelos;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name="pedidos")
@Data
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "monto_total", nullable = false, unique = false)
    private Integer montoTotal;
    @Column(name = "fecha_creacion", nullable = false, unique = false)
    private LocalDate fechaCreacion;
    @Column(name = "fecha_entrega", nullable = false, unique = false)
    private LocalDate fechaEntrega;

    @Column(name = "costo_envio", nullable = false, unique = false)
    private Integer costoEnvio;

    @OneToMany(mappedBy = "pedido")
    @JsonManagedReference(value = "relacionpedidoproducto")
    private List<Producto> productos;

    public Pedido() {
    }

    public Pedido(Integer id, Integer montoTotal, LocalDate fechaCreacion, LocalDate fechaEntrega, Integer costoEnvio, List<Producto> productos) {
        this.id = id;
        this.montoTotal = montoTotal;
        this.fechaCreacion = fechaCreacion;
        this.fechaEntrega = fechaEntrega;
        this.costoEnvio = costoEnvio;
        this.productos = productos;
    }

}