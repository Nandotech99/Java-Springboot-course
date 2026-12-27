package com.dscommerce.dscommerce.Entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "tb_product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY  )
    private Long id;

    private String name;

    @Column(columnDefinition = "TEXT") // PARA DEFINIR Q A COLUNA IRA TER UM TEXTO LONGO
    private String description;

    private double price;

    private String imgUrl;

    @ManyToMany
    @JoinTable( name = "tb_product_category",// NOME DA TABELA
            joinColumns= @JoinColumn(name = "product_id"), // JA Q ESTOU NA CLASSE PRODUTO USO JOIN COLUNM
            inverseJoinColumns = @JoinColumn(name = "category_id")) // O INVERSO É SEMPRE A OUTRA CLASSE

    private Set<Category> categories=new HashSet<>();


    @OneToMany(mappedBy = "id.product")
    private Set<OrderItem> itens=new HashSet<>();



    public Product(Long id, String name, String description, double price, String imgUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.imgUrl = imgUrl;
    }

    public Product() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }
    public Set<Category> getCategories() {
        return categories;
    }

    public Set<OrderItem> getItems() {
        return itens;
    }
    public List<Order> getOrders() {
        return itens.stream().map(x -> x.getOrder()).toList();
    }
}
