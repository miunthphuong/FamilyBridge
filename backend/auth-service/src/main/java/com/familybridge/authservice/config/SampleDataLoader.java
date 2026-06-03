package com.familybridge.authservice.config;

import com.familybridge.authservice.service.AuthService;
import com.familybridge.common.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class SampleDataLoader implements ApplicationRunner {

    private final AuthService authService;
    private final UserRepository userRepository;

    @Override
    public void run(ApplicationArguments args) {
        String email = "demo@familybridge.local";
        try {
            if (userRepository.findByEmail(email).isEmpty()) {
                authService.registerUser("Demo User", email, "Password123!");
                log.info("Created sample auth user: {}", email);
            } else {
                log.info("Sample auth user already exists: {}", email);
            }
        } catch (Exception ex) {
            log.warn("Unable to create sample auth user {}: {}", email, ex.getMessage());
        }
    }
}
