package com.dineperks.repository;

import com.dineperks.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

//public interface OrderRepository extends MongoRepository<Order, String> {
//    List<Order> findByUserId(String userId);
//
//    double getMonthlyRevenue();
//}

public interface OrderRepository extends MongoRepository<Order, String> {

    long count();

    @Query(value = "{ 'createdAt': { $gte: ?0, $lte: ?1 } }",
            fields = "{ 'total': 1 }")
    List<Order> findOrdersInDateRange(LocalDateTime start, LocalDateTime end);

    List<Order> findByUserId(String userId);
}

