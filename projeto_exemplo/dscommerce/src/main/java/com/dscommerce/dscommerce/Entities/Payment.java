package com.dscommerce.dscommerce.Entities;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name="tb_payment")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TIMESTAMP WITHOUT TIME ZONE")// TER O HORIAO SEM FUSO HORARIO
    private Instant moment;


    // O PAGAMENTO DEPENDE DO PEDIDO PARA EXISTIR
    @OneToOne
    @MapsId // MAPEAR AS CHAVES PRIMARIAS, LOGO, O ID DA CLASSE PAYMENT É O MESMO DA CLASSE ORDER
    private Order order;

    public Payment(Long id, Instant moment, Order order) {
        this.id = id;
        this.moment = moment;
        this.order = order;
    }

    public Payment() {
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

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}
