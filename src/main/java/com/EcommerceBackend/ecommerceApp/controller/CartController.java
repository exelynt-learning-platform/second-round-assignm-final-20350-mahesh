package com.EcommerceBackend.ecommerceApp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EcommerceBackend.ecommerceApp.entity.Cart;
import com.EcommerceBackend.ecommerceApp.repository.CartRepository;
import com.EcommerceBackend.ecommerceApp.repository.ProductRepository;
import com.EcommerceBackend.ecommerceApp.repository.UserRepository;

import com.EcommerceBackend.ecommerceApp.repository.UserRepository;


@RestController
@RequestMapping("/cart")
public class CartController {
	    private final CartRepository cartRepository;
	    private final ProductRepository productRepository;
	    private final UserRepository userRepository;

        public CartController(CartRepository cartRepository, ProductRepository productRepository, UserRepository userRepository) {
            this.cartRepository = cartRepository;
            this.productRepository = productRepository;
            this.userRepository = userRepository;
        }

	    @PostMapping("/add")
	    public Cart addToCart(@RequestParam Long userId, @RequestParam Long productId, int qty) {
	        Cart cart = new Cart();
	        cart.setUser(userRepository.findById(userId).orElseThrow());
	        cart.setProduct(productRepository.findById(productId).orElseThrow());
	        cart.setQuantity(qty);
	        return cartRepository.save(cart);
	    }

	    @GetMapping("/{userId}")
	    public List<Cart> getCart(@PathVariable Long userId) {
	        return cartRepository.findByUser(userRepository.findById(userId).orElseThrow());
	    }

}
