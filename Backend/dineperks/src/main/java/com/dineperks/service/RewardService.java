package com.dineperks.service;

import com.dineperks.model.Reward;
import com.dineperks.repository.RewardRepository;
import com.dineperks.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RewardService {

    private final RewardRepository rewardRepo;
    private final UserRepository userRepo;

    public RewardService(RewardRepository rewardRepo, UserRepository userRepo) {
        this.rewardRepo = rewardRepo;
        this.userRepo = userRepo;
    }

    // ✅ PUBLIC / USER
    public List<Reward> getAllRewards() {
        return rewardRepo.findAll();
    }

    // 🔐 USER ONLY (JWT REQUIRED)
    public Optional<Reward> redeem(String rewardId) {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            return Optional.empty();
        }

        String email = auth.getName(); // JWT subject

        var userOpt = userRepo.findByEmail(email);
        if (userOpt.isEmpty()) return Optional.empty();

        var rewardOpt = rewardRepo.findById(rewardId);
        if (rewardOpt.isEmpty()) return Optional.empty();

        var user = userOpt.get();
        var reward = rewardOpt.get();

        // ✅ FIXED: int vs int comparison
        if (user.getPoints() >= reward.getRequiredPoints()) {
            user.setPoints(user.getPoints() - reward.getRequiredPoints());
            userRepo.save(user);
            return Optional.of(reward);
        }

        return Optional.empty();
    }
}
