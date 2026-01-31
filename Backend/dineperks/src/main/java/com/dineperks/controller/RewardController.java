package com.dineperks.controller;

import com.dineperks.service.RewardService;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//@RestController
//@RequestMapping("/api/rewards")
//public class RewardController {
//
//    private final RewardService service;
//
//    public RewardController(RewardService service) {
//        this.service = service;
//    }
//
//    // ✅ PUBLIC (or AUTHENTICATED – your choice in SecurityConfig)
//    @GetMapping
//    public ResponseEntity<List<Reward>> getAll() {
//        return ResponseEntity.ok(service.getAllRewards());
//    }
//
//    // 🔐 USER ONLY (JWT REQUIRED)
//    @PostMapping("/{rewardId}/redeem")
//    public ResponseEntity<?> redeem(@PathVariable String rewardId) {
//
//        return service.redeem(rewardId)
//                .map(reward -> ResponseEntity.ok(
//                        Map.of("redeemed", reward)
//                ))
//                .orElseGet(() ->
//                        ResponseEntity.badRequest().body(
//                                Map.<String, Reward>of()
//                        )
//                );
//    }
//}

@RestController
@RequestMapping("/api/rewards")
public class RewardController {

    private final RewardService rewardService;

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    @PostMapping("/redeem/{id}")
    public ResponseEntity<?> redeem(
            @PathVariable String id,
            Authentication authentication
    ) {
        String email = authentication.name();
        return ResponseEntity.ok(
                rewardService.redeem(id)
        );
    }
}
