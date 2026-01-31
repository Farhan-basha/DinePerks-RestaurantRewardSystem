package com.dineperks.controller;

import com.dineperks.dto.LoginRequest;
import com.dineperks.model.User;
import com.dineperks.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        String email = request.getEmail();
        String password = request.getPassword();

//        System.out.println("LOGIN REQUEST → email=" + email + ", password=" + password);

        Map<String, Object> result = authService.login(email, password);

//        System.out.println("LOGIN RESPONSE READY");

        return ResponseEntity.ok(result);
    }



    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            authService.register(user);
            return ResponseEntity.ok(
                    Map.of("message", "User registered successfully")
            );
        } catch (Exception e) {
            e.printStackTrace(); // 🔥 THIS IS CRITICAL
            return ResponseEntity.status(500).body(
                    Map.of(
                            "exception", e.getClass().getName(),
                            "message", e.getMessage()
                    )
            );
        }
    }

}
