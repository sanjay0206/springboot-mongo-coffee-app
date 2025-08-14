package com.spring.mongo.coffeeapp.controller;

import com.spring.mongo.coffeeapp.model.Order;
import com.spring.mongo.coffeeapp.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
//@CrossOrigin(originPatterns = "http://localhost:5173")
public class OrderController {

    @Autowired
    private final OrderService orderService;

    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return orderService.createOrder(order);
    }

    @GetMapping("/{userId}")
    public List<Order> getOrders(@PathVariable String userId) {
        return orderService.getOrdersByUserId(userId);
    }
}
