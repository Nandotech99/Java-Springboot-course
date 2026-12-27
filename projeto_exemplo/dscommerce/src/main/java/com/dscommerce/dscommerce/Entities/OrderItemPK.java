package com.dscommerce.dscommerce.Entities;

import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class OrderItemPK {
    // CLASSE PARA DEFINIR A CHAVE PRIMARIA COMPOSTA DA ENTIDADE ORDERITEM

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Order order;

    public OrderItemPK(Product product, Order order) {
        this.product = product;
        this.order = order;
    }

    public OrderItemPK() {
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}
