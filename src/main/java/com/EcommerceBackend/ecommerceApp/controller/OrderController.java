package com.EcommerceBackend.ecommerceApp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.EcommerceBackend.ecommerceApp.service.OrderService;
import org.springframework.web.bind.annotation.RequestParam;

import com.EcommerceBackend.ecommerceApp.entity.Order;
import com.EcommerceBackend.ecommerceApp.service.OrderService;



@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final com.EcommerceBackend.ecommerceApp.repository.OrderRepository orderRepository;

    public OrderController(OrderService orderService, com.EcommerceBackend.ecommerceApp.repository.OrderRepository orderRepository) {
        this.orderService = orderService;
        this.orderRepository = orderRepository;
    }

    @PostMapping("/checkout/{userId}")
    public Order createOrder(@PathVariable Long userId, @RequestParam String address) {
        return orderService.createOrderFromCart(userId, address);
    }

    @GetMapping("/{userId}")
    public List<Order> getOrders(@PathVariable Long userId) {
        return orderRepository.findAll();
    }
}
