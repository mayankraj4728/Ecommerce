package com.example.ecommerce.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    private String id;
    private String orderId;
    private double amount;
    private String status; // PENDING, SUCCESS
    private Instant createdAt;
}
