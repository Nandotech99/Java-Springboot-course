package com.dscommerce.dscommerce.Entities;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "tb_order")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TIMESTAMP WITHOUT TIME ZONE")// TER O HORIAO SEM FUSO HORARIO
    private Instant moment;

    @Column(name = "STATUS")
    private OrderStatus orderStatus;

    // A CLASSE ORDER PERTENCE HÁ 1 USER, ENTAO ELE DEVE TER ESSE ATRIBUTO
    // INDICAR QUE A RELAÇÃO É MUITOS PARA 1
    // CIRAR UMA COLUNA PARA ADICONAR A CHAVE ESTRANGEIRA, JA QUE ELA FICA SEMPRE DO LADO N
    @ManyToOne
    @JoinColumn(name = "client_id")
    private User client; // NOME DO ATRIBUTO DA CLASSE MUITOS

    // O ORDER NÃO DEPENDE DO PAYMENTE PARA EXISTIR, LOGO,
    // USAMOS O MAPPEDBY JUNTO COM O CASCADE TYPE PARA RELACIONAR AS CLASSE
    @OneToOne(mappedBy = "order",cascade = CascadeType.ALL)// NOME DO ATRIBUTO ORDER DA CLSSE PAYMENT E O CASCADE TYPE
    private Payment payment;

    // PERMITE QUE A CLASSE OREDER PEGUE OS ITEMS DA CLASSE ORDER ITEM
    @OneToMany(mappedBy = "id.order")
    private Set<OrderItem> itens= new HashSet<>();

    public Order(Long id, Instant moment, OrderStatus orderStatus) {
        this.id = id;
        this.moment = moment;
        this.orderStatus = orderStatus;
    }

    public Order() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getMoment() {
        return moment;
    }

    public void setMoment(Instant moment) {
        this.moment = moment;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public void setClient(User client) {
        this.client = client;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public Set<OrderItem> getItens() {
        return itens;
    }

    public Payment getPayment() {
        return payment;
    }

    public User getClient() {
        return client;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", moment=" + moment +
                ", orderStatus=" + orderStatus +
                '}';
    }
    public Set<OrderItem> getItems() {
        return itens;
    }
    public List<Product> getProducts() {
        return itens.stream().map(x -> x.getProduct()).toList();
    }
}
