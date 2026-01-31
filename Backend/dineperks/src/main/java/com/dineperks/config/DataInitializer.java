package com.dineperks.config;

import com.dineperks.model.Role;
import com.dineperks.model.User;
import com.dineperks.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdmin(UserRepository userRepo,
                                PasswordEncoder encoder) {

        return args -> {
            if (!userRepo.existsByEmail("admin@dineperks.com")) {
                User admin = new User();
                admin.setEmail("admin@dineperks.com");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole(Role.ROLE_ADMIN);
                userRepo.save(admin);
            }
        };
    }
}
