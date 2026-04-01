package com.EcommerceBackend.ecommerceApp.repository;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EcommerceBackend.ecommerceApp.entity.Cart;
import com.EcommerceBackend.ecommerceApp.entity.Product;
import com.EcommerceBackend.ecommerceApp.entity.User;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

		    List<Cart> findByUser(User user);

		    Optional<Cart> findByUserAndProduct(User user, Product product);
		}

