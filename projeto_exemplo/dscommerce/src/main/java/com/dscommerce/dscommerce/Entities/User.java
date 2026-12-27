package com.dscommerce.dscommerce.Entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity // INDICA QUE A CLASSE É UMA ENTIDADE
@Table(name="tb_user") // INDICA QUAL TABELA A CLASSE SE REFERENCIA
public class User {
    @Id // INDICA QUE O ATRIBUTO É UM ID
    @GeneratedValue(strategy = GenerationType.IDENTITY) // INDICA QUE O ID GERA AUTOMATICAMENTE
    private Long Id;

    private String name;

    @Column(unique = true) // PARA DEFINIR Q ESSA COLUNA É UNICA E NÃO IRA SE REPETIR
    private String email;

    private String phone;

    private String password;

    //ASSOCIAÇÃO PARA TER O RELACIONAMENTO de 1 PARA N
    @OneToMany(mappedBy = "client")
    private List<Order> orders = new ArrayList<>();

    public User() {
    }

    public User(Long id, String name, String email, String phone, String password) {
        Id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }

    public List<Order> getOrders() {
        return orders;
    }
    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
