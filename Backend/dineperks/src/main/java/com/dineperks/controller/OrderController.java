package com.dineperks.controller;

import com.dineperks.model.Order;
import com.dineperks.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody Order order, Authentication auth) {
        // trust userId provided or override from auth principal:
        String userId = (String) auth.getPrincipal();
        order.setUserId(userId);
        Order saved = service.placeOrder(order);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/me")
    public ResponseEntity<List<Order>> myOrders(Authentication auth) {
        String userId = (String) auth.getPrincipal();
        return ResponseEntity.ok(service.getOrdersForUser(userId));
    }
}
