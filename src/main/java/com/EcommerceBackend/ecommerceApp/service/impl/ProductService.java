package com.EcommerceBackend.ecommerceApp.service.impl;

import java.util.List;

import com.EcommerceBackend.ecommerceApp.entity.Product;

public abstract class ProductService {
	 abstract Product create(Product product);
	    abstract List<Product> getAll();
	    abstract Product update(Long id, Product product);
	    abstract void delete(Long id);
}
