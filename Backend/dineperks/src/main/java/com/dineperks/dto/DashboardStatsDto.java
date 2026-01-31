package com.dineperks.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardStatsDto {
    private double monthlyRevenue;
    private long totalOrders;
    private long activeUsers;
    private long rewardsRedeemed;
}
