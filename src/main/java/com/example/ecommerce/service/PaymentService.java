package com.example.ecommerce.service;

import com.example.ecommerce.model.Payment;
import com.example.ecommerce.repository.PaymentRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepo;
    private final OrderService orderService;
    private final RazorpayClient razorpayClient;

    public PaymentService(PaymentRepository paymentRepo,
                          OrderService orderService,
                          RazorpayClient razorpayClient) {
        this.paymentRepo = paymentRepo;
        this.orderService = orderService;
        this.razorpayClient = razorpayClient;
    }

    public JSONObject createPayment(String orderId, double amount) throws Exception {

        // 1. Create Razorpay Order
        JSONObject options = new JSONObject();
        options.put("amount", (int) (amount * 100)); // convert to paise
        options.put("currency", "INR");
        options.put("receipt", orderId);

        Order razorpayOrder = razorpayClient.orders.create(options);

        // 2. Save payment in DB
        Payment payment = new Payment(
                null,
                orderId,
                amount,
                "PENDING",
                Instant.now()
        );
        paymentRepo.save(payment);

        // 3. Extract Razorpay Order ID (IMPORTANT FIX)
        String razorpayOrderId = (String) razorpayOrder.get("id");

        // 4. Send response
        JSONObject response = new JSONObject();
        response.put("razorpayOrderId", razorpayOrderId);
        response.put("orderId", orderId);
        response.put("amount", amount);
        response.put("status", "PENDING");

        return response;
    }

    public void handleWebhook(String orderId) {
        orderService.markOrderPaid(orderId);
    }
}
