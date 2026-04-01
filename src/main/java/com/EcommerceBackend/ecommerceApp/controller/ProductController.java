package com.EcommerceBackend.ecommerceApp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.EcommerceBackend.ecommerceApp.entity.Product;
import com.EcommerceBackend.ecommerceApp.repository.ProductRepository;




@RestController
@RequestMapping("/product")
public class ProductController {
	 private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

	    @PostMapping
	    public Product create(@RequestBody Product p) {
	        return productRepository.save(p);
	    }

	    @GetMapping
	    public List<Product> getAll() {
	        return productRepository.findAll();
	    }

	    @PutMapping("/{id}")
	    public Product update(@PathVariable Long id, @RequestBody Product p) {
	        Product product = productRepository.findById(id).orElseThrow();
	        product.setName(p.getName());
	        product.setPrice(p.getPrice());
	        return productRepository.save(product);
	    }

	    @DeleteMapping("/{id}")
	    public String delete(@PathVariable Long id) {
	        productRepository.deleteById(id);
	        return "Deleted";
	    }

}
