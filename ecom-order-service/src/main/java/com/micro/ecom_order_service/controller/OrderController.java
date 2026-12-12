package com.micro.ecom_order_service.controller;

import com.micro.ecom_order_service.services.OrderService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/{productid}")
    public String placeOrder(@PathVariable Long productid)
    {
        return orderService.placeOrder(productid);
    }
}
