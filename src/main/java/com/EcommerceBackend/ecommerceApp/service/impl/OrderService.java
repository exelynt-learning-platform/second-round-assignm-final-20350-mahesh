package com.EcommerceBackend.ecommerceApp.service.impl;

import java.util.List;

import com.EcommerceBackend.ecommerceApp.entity.Order;

public interface OrderService {
	 Order createOrder(Long userId);
	    List<Order> getOrders(Long userId);
	}

