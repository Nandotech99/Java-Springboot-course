package com.nando.Desafio_Componentes_Injecao_Dependencia.Service;

import com.nando.Desafio_Componentes_Injecao_Dependencia.Entity.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private ShippingService shippingService;

    public double total(Order order){
        double subtotal=order.getBasic()*(1-order.getDiscount()/100);
        return subtotal + shippingService.shipment(order);
    }
}
