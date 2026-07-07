package com.paschoal.desafio;

import com.paschoal.desafio.entities.Order;
import com.paschoal.desafio.services.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class DesafioApplication implements CommandLineRunner {

    private OrderService orderService;

    public DesafioApplication(OrderService orderService) {
        this.orderService = orderService;
    }

    public static void main(String[] args) {
        SpringApplication.run(DesafioApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Order order1 = new Order(1034, 150.0, 20.0);
        Order order2 = new Order(2282, 800.0, 10.0);
        Order order3 = new Order(1309, 95.90, 0.0);

        System.out.printf("Pedido código %d Valor total: R$ %.2f%n", order1.getCode(), orderService.total(order1));
        System.out.printf("Pedido código %d Valor total: R$ %.2f%n", order2.getCode(), orderService.total(order2));
        System.out.printf("Pedido código %d Valor total: R$ %.2f%n", order3.getCode(), orderService.total(order3));
    }
}
