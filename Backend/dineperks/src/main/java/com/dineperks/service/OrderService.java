package com.dineperks.service;

import com.dineperks.model.Order;
import com.dineperks.model.User;
import com.dineperks.repository.OrderRepository;
import com.dineperks.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final UserRepository userRepo;

    public OrderService(OrderRepository orderRepo, UserRepository userRepo) {
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
    }

    public Order placeOrder(Order order) {
        // calculate points to add as example
        int earnedPoints = (int) Math.round(order.getTotalPrice() / 10.0); // 1 point per $10
        order = orderRepo.save(order);

        userRepo.findById(order.getUserId()).ifPresent(user -> {
            user.setPoints(user.getPoints() + earnedPoints);
            userRepo.save(user);
        });

        return order;
    }

    public List<Order> getOrdersForUser(String userId) {
        return orderRepo.findByUserId(userId);
    }
}
