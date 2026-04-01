package com.EcommerceBackend.ecommerceApp.repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EcommerceBackend.ecommerceApp.entity.User;

import com.EcommerceBackend.ecommerceApp.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

		    List<Order> findByUser(User user);
		}

