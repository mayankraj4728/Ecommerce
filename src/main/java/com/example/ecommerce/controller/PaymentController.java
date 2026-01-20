package com.example.ecommerce.controller;

import com.example.ecommerce.service.PaymentService;
import org.json.JSONObject;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public String create(@RequestParam String orderId,
                         @RequestParam double amount) throws Exception {

        JSONObject response = service.createPayment(orderId, amount);
        return response.toString();
    }
}
