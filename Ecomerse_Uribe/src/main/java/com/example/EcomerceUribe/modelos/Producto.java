package com.example.EcomerceUribe.modelos;

import com.example.EcomerceUribe.ayudas.Categoria;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="productos")
@Data
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="name",nullable = false, unique = false, length = 50)
    private String nombre;
    // String fotografia
    @Column(name = "fotografia", nullable = false)
    private String fotografia;

    // String descripcion
    @Column(name = "descripcion", nullable = true)
    private String descripcion;

    // ENUM categoria (Camiseta, Pantalon, vestido, Interior, Zapato, Chaqueta, Polo, Bermuda, Accesorio)
    @Enumerated(EnumType.STRING)
    @Column(name = "categoria", nullable = false)
    private Categoria categoria;

    // Integer precioUnitario
    @Column(name = "precio_unitario", nullable = false)
    private Integer precioUnitario;

    // String marca
    @Column(name = "marca", nullable = false)
    private String marca;

    // boolean aplicaDescuento
    @Column(name = "aplica_descuento", nullable = false)
    private boolean aplicaDescuento;

    @ManyToOne
    @JoinColumn(name = "fk_pedido", referencedColumnName = "id")
    @JsonBackReference(value = "relacionpedidoproducto")
    private Pedido pedido;

    public Producto() {
    }

    public Producto(Integer id, String fotografia, String descripcion, Categoria categoria, Integer precioUnitario, String marca, boolean aplicaDescuento, Pedido pedido) {
        this.id = id;
        this.fotografia = fotografia;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.precioUnitario = precioUnitario;
        this.marca = marca;
        this.aplicaDescuento = aplicaDescuento;
        this.pedido = pedido;
    }
}