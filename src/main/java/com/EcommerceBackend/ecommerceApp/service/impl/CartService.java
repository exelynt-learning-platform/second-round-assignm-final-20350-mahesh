package com.EcommerceBackend.ecommerceApp.service.impl;



import java.util.List;

import com.EcommerceBackend.ecommerceApp.entity.Cart;

public abstract class CartService {
	 abstract Cart addToCart(Long userId, Long productId, int qty);
	    abstract List<Cart> getCart(Long userId);
	    abstract void removeItem(Long cartId);
	}

