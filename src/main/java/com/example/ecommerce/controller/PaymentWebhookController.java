package com.example.ecommerce.controller;

import com.example.ecommerce.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks")
public class PaymentWebhookController {

    private final PaymentService service;

    public PaymentWebhookController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/payment")
    public String webhook(@RequestParam String orderId) {
        // For class/demo: directly mark payment as successful
        service.handleWebhook(orderId);
        return "Webhook processed successfully";
    }
}
