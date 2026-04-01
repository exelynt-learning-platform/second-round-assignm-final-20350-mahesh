package com.EcommerceBackend.ecommerceApp.service;

import com.EcommerceBackend.ecommerceApp.entity.Order;
import com.EcommerceBackend.ecommerceApp.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PaymentService {

    private final OrderRepository orderRepository;

    public PaymentService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public String createPaymentSession(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (!"CREATED".equals(order.getStatus())) {
            throw new RuntimeException("Order cannot be paid for or is already paid");
        }

        // Simulating returning a stripe session URL
        String mockSessionUrl = "https://checkout.stripe.mock/pay/" + UUID.randomUUID().toString();
        
        // In a strictly simulated setup without webhooks, we mark it paid immediately or wait for callback
        // order.setStatus("PAID");
        // orderRepository.save(order);
        
        return mockSessionUrl;
    }

    public void handlePaymentSuccess(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        
        order.setStatus("PAID");
        orderRepository.save(order);
    }
}
