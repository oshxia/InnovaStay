package com.innovastay.controller;

import com.innovastay.entity.Payment;
import com.innovastay.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Payment> getAll() {
        return service.findAll(); 
    }

    @PostMapping
    public boolean process(@RequestBody Payment payment) {
        return service.processPayment(payment);
    }
}
