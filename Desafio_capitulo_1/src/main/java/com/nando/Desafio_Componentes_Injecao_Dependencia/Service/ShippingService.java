package com.nando.Desafio_Componentes_Injecao_Dependencia.Service;

import com.nando.Desafio_Componentes_Injecao_Dependencia.Entity.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {

    public  double shipment (Order order){
        double shipment;
       if(order.getBasic()<100){
        shipment=20;
       } else if (order.getBasic()<200) {
          shipment=12;
       }else {
           shipment=0;
       }
        return shipment;
    }
}
