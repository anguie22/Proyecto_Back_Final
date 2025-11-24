package com.example.Ecomerse_Uribe.modelos;

import com.example.Ecomerse_Uribe.ayudas.Cargos;
import com.example.Ecomerse_Uribe.ayudas.Sedes;
import jakarta.persistence.*;

@Entity
@Table(name = "empleados")


public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "cargo", nullable = false, unique = false)
    private Cargos cargo;
    @Column(name = "salario", nullable = false, unique = false)
    private Integer salario;
    @Enumerated(EnumType.STRING)
    @Column(name = "sedes", nullable = false, unique = false)
    private Sedes sedes;

    public Empleado() {
    }

    public Empleado(Integer id, Cargos cargo, Integer salario, Sedes sedes) {
        this.id = id;
        this.cargo = cargo;
        this.salario = salario;
        this.sedes = sedes;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Cargos getCargo() {
        return cargo;
    }

    public void setCargo(Cargos cargo) {
        this.cargo = cargo;
    }

    public Integer getSalario() {
        return salario;
    }

    public void setSalario(Integer salario) {
        this.salario = salario;
    }

    public Sedes getSedes() {
        return sedes;
    }

    public void setSedes(Sedes sedes) {
        this.sedes = sedes;
    }
}
