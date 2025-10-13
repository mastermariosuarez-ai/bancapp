package com.interpy.bancapp.Mario.Suarez.bancapp.entity;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class TipoCuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre; // Ahorro, Corriente, etc.

    @OneToMany(mappedBy = "tipoCuenta")
    private List<Cuenta> cuentas;
}
