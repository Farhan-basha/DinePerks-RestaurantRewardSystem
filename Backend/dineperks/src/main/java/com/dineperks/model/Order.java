package com.dineperks.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Data
@Document(collection = "orders")
public class Order {
    @Id
    private String id;
    private String userId;
    private List<OrderItem> items;
    private double totalPrice;
    private Instant createdAt = Instant.now();
    private String status; // e.g., PLACED, COMPLETED, CANCELLED

    public double getTotal() {
        return 0;
    }

    // constructors, getters, setters

    public static class OrderItem {
        private String menuItemId;
        private int quantity;
        private double price;
        // getters & setters
    }
}
