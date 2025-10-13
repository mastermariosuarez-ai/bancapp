package com.interpy.bancapp.Mario.Suarez.bancapp.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numero;
    private Double saldo;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "tipo_cuenta_id")
    private TipoCuenta tipoCuenta;

    @OneToMany(mappedBy = "cuenta", cascade = CascadeType.ALL)
    private List<Deposito> depositos = new ArrayList<>();

    @OneToMany(mappedBy = "cuentaOrigen")
    private List<Transferencia> transferenciasOrigen = new ArrayList<>();

    @OneToMany(mappedBy = "cuentaDestino")
    private List<Transferencia> transferenciasDestino = new ArrayList<>();

    // constructores, getters and setter
}