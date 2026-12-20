package com.scaler.paymentservicefeb25.controller;


import com.scaler.paymentservicefeb25.services.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    private PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/initiate/{orderId}")
    public String initiatePayment(@PathVariable("orderId") String orderId) {
        return paymentService.initiatePayment(
                Long.valueOf(orderId),
                "872456784"
        );
    }
}
