package com.EcommerceBackend.ecommerceApp.service;

import com.EcommerceBackend.ecommerceApp.entity.Cart;
import com.EcommerceBackend.ecommerceApp.entity.Order;
import com.EcommerceBackend.ecommerceApp.entity.User;
import com.EcommerceBackend.ecommerceApp.repository.CartRepository;
import com.EcommerceBackend.ecommerceApp.repository.OrderRepository;
import com.EcommerceBackend.ecommerceApp.repository.UserRepository;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, CartRepository cartRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Order createOrderFromCart(Long userId, String address) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Cart> cartItems = cartRepository.findByUser(user);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        double total = 0;
        for (Cart item : cartItems) {
            total += item.getProduct().getPrice() * item.getQuantity();
            // Optional: Decrease product stock logic here
        }

        Order order = new Order();
        order.setUser(user);
        order.setTotalPrice(total);
        order.setStatus("CREATED");
        order.setAddress(address);

        Order savedOrder = orderRepository.save(order);

        // Clear the cart after creating the order
        cartRepository.deleteAll(cartItems);

        return savedOrder;
    }
}
