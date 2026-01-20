package com.example.ecommerce.service;

import com.example.ecommerce.model.*;
import com.example.ecommerce.repository.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final CartRepository cartRepo;
    private final ProductRepository productRepo;

    public OrderService(OrderRepository orderRepo,
                        CartRepository cartRepo,
                        ProductRepository productRepo) {
        this.orderRepo = orderRepo;
        this.cartRepo = cartRepo;
        this.productRepo = productRepo;
    }

    public Order createOrder(String userId) {
        List<CartItem> cartItems = cartRepo.findByUserId(userId);
        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        double total = 0;
        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem cart : cartItems) {
            Product product = productRepo.findById(cart.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            total += product.getPrice() * cart.getQuantity();
            orderItems.add(
                    new OrderItem(
                            product.getId(),
                            cart.getQuantity(),
                            product.getPrice()
                    )
            );
        }

        Order order = new Order(
                null,
                userId,
                total,
                "CREATED",
                Instant.now(),
                orderItems
        );

        cartRepo.deleteAll(cartItems);
        return orderRepo.save(order);
    }

    public Order getOrder(String orderId) {
        return orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public void markOrderPaid(String orderId) {
        Order order = getOrder(orderId);
        order.setStatus("PAID");
        orderRepo.save(order);
    }
}
