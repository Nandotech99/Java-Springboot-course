package com.dsdesafio_02.desafio_Modelo_Dominio_ORM.Entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tb_atividade")
public class Atividade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    private Double preco;

   @OneToMany (mappedBy = "atividade")
    private Set<Bloco> blocos=new HashSet<>();

   @ManyToOne
   @JoinColumn(name = "categoria_id")
   private Categoria categoria_id;

    public Set<Partipante> getPartipantes() {
        return partipantes;
    }

    public Categoria getCategoria_id() {
        return categoria_id;
    }

    @ManyToMany(mappedBy = "atividades")
   private Set<Partipante>partipantes=new HashSet<>();

    public Atividade(Long id, String nome, String descricao, Double preco) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    public Atividade() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Set<Bloco> getBlocos() {
        return blocos;
    }
}
