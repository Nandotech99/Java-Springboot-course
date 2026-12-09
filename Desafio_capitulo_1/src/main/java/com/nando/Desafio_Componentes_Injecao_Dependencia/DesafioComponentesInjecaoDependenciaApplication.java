package com.nando.Desafio_Componentes_Injecao_Dependencia;

import com.nando.Desafio_Componentes_Injecao_Dependencia.Entity.Order;
import com.nando.Desafio_Componentes_Injecao_Dependencia.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DesafioComponentesInjecaoDependenciaApplication implements CommandLineRunner {
	public static void main(String[] args) {
		SpringApplication.run(DesafioComponentesInjecaoDependenciaApplication.class, args);
	}

	@Autowired
	private OrderService orderService;

	@Override
	public void run(String... args) throws Exception {
		Order order1= new Order(1034,150.0,20.0);
		System.out.print("Pedido código: "+order1.getCode()+"\n");
		System.out.print("Valor total: R$"+orderService.total(order1)+"\n");
		System.out.printf("\n");

		Order order2= new Order(2282,800.0,10.0);
		System.out.print("Pedido código: "+order2.getCode()+"\n");
		System.out.print("Valor total: R$"+orderService.total(order2)+"\n");
		System.out.printf("\n");

		Order order3= new Order(1309,95.9,0.0);
		System.out.print("Pedido código: "+order3.getCode()+"\n");
		System.out.print("Valor total: R$"+orderService.total(order3)+"\n");	}
}
