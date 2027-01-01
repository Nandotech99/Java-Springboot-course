package com.example.demo.entitie;

import jakarta.persistence.*;
import java.time.*;
import org.hibernate.grammars.hql.HqlParser;
import org.springframework.transaction.annotation.Transactional;

@Entity
@Table(name = "tb_carro")
public class Carro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String modelo;
    private String placa;
    private Double preco;
    private  LocalDate dataFabricacao;

    public Carro(Long id, String modelo, String placa, Double preco, LocalDate dataFabricacao) {
        this.id = id;
        this.modelo = modelo;
        this.placa = placa;
        this.preco = preco;
        this.dataFabricacao=dataFabricacao;
    }

    public LocalDate getDataFabricacao() {
        return dataFabricacao;
    }

    public void setDataFabricacao(LocalDate dataFabricacao) {
        this.dataFabricacao = dataFabricacao;
    }

    public Carro() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
}
