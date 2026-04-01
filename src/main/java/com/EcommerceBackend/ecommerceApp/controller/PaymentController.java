package com.EcommerceBackend.ecommerceApp.controller;

import com.EcommerceBackend.ecommerceApp.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create-session/{orderId}")
    public ResponseEntity<String> createPaymentSession(@PathVariable Long orderId) {
        String sessionUrl = paymentService.createPaymentSession(orderId);
        return ResponseEntity.ok(sessionUrl);
    }

    @PostMapping("/success/{orderId}")
    public ResponseEntity<String> confirmPayment(@PathVariable Long orderId) {
        paymentService.handlePaymentSuccess(orderId);
        return ResponseEntity.ok("Payment Successful! Order is now PAID.");
    }
}
