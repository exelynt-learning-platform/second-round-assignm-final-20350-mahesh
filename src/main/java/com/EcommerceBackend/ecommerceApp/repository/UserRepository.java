package com.EcommerceBackend.ecommerceApp.repository;




import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EcommerceBackend.ecommerceApp.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	    Optional<User> findByEmail(String email);
	}


