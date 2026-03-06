package com.carros.locadora.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Carro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;
    private String marca;
    private String cor;
    private int ano;
    private String placa;

    private boolean alugado;

    public Carro() {}

    public Carro(String model, String marca, String cor, int ano, String placa) {
        this.model = model;
        this.marca = marca;
        this.cor = cor;
        this.ano = ano;
        this.placa = placa;
        this.alugado = false;
    }

    public Long getId() { return id; }

    public String getModel() { return model; }
    public void setModel(String model) {
        this.model = model;
    }

    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getAno() { return ano; }
    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public boolean isAlugado() { return alugado; }

    public void alugar(){
        if (alugado){
            throw new IllegalArgumentException("O carro já está alugado");
        }
        this.alugado = true;
    }

    public void devolver(){
        if (!alugado){
            throw new IllegalArgumentException("O carro já está disponivel");
        }
        this.alugado = false;
    }
}
