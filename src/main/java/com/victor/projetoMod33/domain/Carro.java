package com.victor.projetoMod33.domain;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Carro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String modelo;

    private Integer ano;

    @ManyToOne
    @JoinColumn(name = "marca_id")
    private Marca marca;

    @ManyToMany
    @JoinTable(
            name = "carro_acessorio",
            joinColumns = @JoinColumn(name = "carro_id"),
            inverseJoinColumns = @JoinColumn(name = "acessorio_id")
    )
    private List<Acessorio> acessorios;

    public Carro() {}

    public Carro(String modelo, Integer ano, Marca marca) {
        this.modelo = modelo;
        this.ano = ano;
        this.marca = marca;
    }

    // Getters e Setters
}
