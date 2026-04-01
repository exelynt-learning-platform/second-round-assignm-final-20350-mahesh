package com.EcommerceBackend.ecommerceApp.service.impl;

import com.EcommerceBackend.ecommerceApp.entity.User;

public abstract class AuthService { 
	abstract String register(User user);
abstract String login(String email, String password);
	

}
