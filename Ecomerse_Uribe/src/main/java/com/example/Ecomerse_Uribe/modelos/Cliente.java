package com.example.Ecomerse_Uribe.modelos;


import com.example.Ecomerse_Uribe.ayudas.Departamentos;
import jakarta.persistence.*;
;
@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "direccion", nullable = false, length = 150)
    private String direccion;

    @Column(name = "calificacion")
    private Double calificacion;

    @Column(name = "refernciaPago", nullable = false, length = 60)
    private String referenciaPago;

    @Enumerated(EnumType.STRING)
    private Departamentos departamento;

    @Column(name = "ciudad", nullable = false, length = 50)
    private String ciudad;

    public Cliente() {

    }

    public Cliente(Integer id, String direccion, Double calificacion, String referenciaPago, Departamentos departamento, String ciudad) {
        this.id = id;
        this.direccion = direccion;
        this.calificacion = calificacion;
        this.referenciaPago = referenciaPago;
        this.departamento = departamento;
        this.ciudad = ciudad;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(Double calificacion) {
        this.calificacion = calificacion;
    }

    public String getReferenciaPago() {
        return referenciaPago;
    }

    public void setReferenciaPago(String referenciaPago) {
        this.referenciaPago = referenciaPago;
    }

    public Departamentos getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamentos departamento) {
        this.departamento = departamento;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
}
