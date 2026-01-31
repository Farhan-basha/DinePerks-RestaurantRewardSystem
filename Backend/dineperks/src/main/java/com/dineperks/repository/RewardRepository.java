package com.dineperks.repository;

import com.dineperks.model.Reward;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RewardRepository extends MongoRepository<Reward, String> {
    long countByRedeemedTrue();
}
