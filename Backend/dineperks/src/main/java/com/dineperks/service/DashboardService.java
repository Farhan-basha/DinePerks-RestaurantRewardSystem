package com.dineperks.service;

import com.dineperks.dto.DashboardStatsDto;
import com.dineperks.model.Order;
import com.dineperks.repository.OrderRepository;
import com.dineperks.repository.RewardRepository;
import com.dineperks.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class DashboardService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final RewardRepository rewardRepository;

    public DashboardService(OrderRepository orderRepository,
                            UserRepository userRepository,
                            RewardRepository rewardRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.rewardRepository = rewardRepository;
    }

    public DashboardStatsDto getStats() {

        // 📅 Date range: current month
        LocalDateTime startOfMonth = LocalDate.now()
                .withDayOfMonth(1)
                .atStartOfDay();

        LocalDateTime endOfMonth = LocalDate.now()
                .plusMonths(1)
                .withDayOfMonth(1)
                .atStartOfDay()
                .minusSeconds(1);

        // 💰 Monthly revenue (MongoDB stream sum)
        List<Order> monthlyOrders =
                orderRepository.findOrdersInDateRange(startOfMonth, endOfMonth);

        double revenue = monthlyOrders.stream()
                .mapToDouble(Order::getTotal)
                .sum();

        return new DashboardStatsDto(
                revenue,
                orderRepository.count(),
                userRepository.count(),
                rewardRepository.countByRedeemedTrue()
        );
    }
}
