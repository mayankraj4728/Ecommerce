package com.example.ecommerce.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {

    private String productId;
    private int quantity;
    private double price;
}
