package com.paschoal.desafio.services;

import com.paschoal.desafio.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final ShippingService shippingService;

    public OrderService(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    public double total(Order order) {
        double discountValue = order.getBasic() * (order.getDiscount() / 100.0);
        double basicWithDiscount = order.getBasic() - discountValue;
        return basicWithDiscount + shippingService.shipment(order);
    }
}
