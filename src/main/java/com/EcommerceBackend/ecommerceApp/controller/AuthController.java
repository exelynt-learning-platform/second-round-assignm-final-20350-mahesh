package com.EcommerceBackend.ecommerceApp.controller;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.EcommerceBackend.ecommerceApp.entity.User;
import com.EcommerceBackend.ecommerceApp.repository.UserRepository;
import com.EcommerceBackend.ecommerceApp.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository = null;
    private final PasswordEncoder passwordEncoder = null;
    private final JwtUtil jwtUtil = new JwtUtil();

    @PostMapping("/register")
    public String register(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("ROLE_USER");
        userRepository.save(user);
        return "User Registered";
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        User dbUser = userRepository.findByEmail(user.getEmail()).orElseThrow();

        if (passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) {
            return jwtUtil.generateToken(dbUser.getEmail());
        }
        throw new RuntimeException("Invalid Credentials");
    }
}
