package com.familybridge.authservice.service;

import com.familybridge.authservice.dto.AuthTokenResponse;
import com.familybridge.common.entity.User;
import com.familybridge.common.exception.InvalidRequestException;
import com.familybridge.common.exception.ResourceNotFoundException;
import com.familybridge.common.repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.jwt.secret}")
    private String jwtSecret;

    @Value("${app.jwt.expiration}")
    private long jwtExpiration;

    @Transactional
    public User registerUser(String name, String email, String password) {
        // Validate input
        if (userRepository.findByEmail(email).isPresent()) {
            throw new InvalidRequestException("email", "Email already registered");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new InvalidRequestException("name", "Name is required");
        }

        if (password == null || password.length() < 8) {
            throw new InvalidRequestException("password", "Password must be at least 8 characters");
        }

        // Create user
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setRole(User.UserRole.USER);
        user.setIsActive(true);
        user.setEmailVerified(false);

        User savedUser = userRepository.save(user);
        log.info("User registered successfully: {}", email);
        return savedUser;
    }

    public AuthTokenResponse login(String email, String password) {
        User user = userRepository.findActiveByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", email));

        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new InvalidRequestException("password", "Invalid credentials");
        }

        String token = generateJwtToken(user.getId(), email);
        log.info("User logged in successfully: {}", email);

        return AuthTokenResponse.builder()
                .token(token)
                .userId(user.getId())
                .email(user.getEmail())
                .name(user.getName())
                .expiresIn(jwtExpiration)
                .build();
    }

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateJwtToken(UUID userId, String email) {
        return Jwts.builder()
                .setSubject(userId.toString())
                .claim("email", email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(getSigningKey())
                .compact();
    }

    public UUID validateJwtToken(String token) {
        try {
            return UUID.fromString(Jwts.parser()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject());
        } catch (Exception e) {
            log.warn("Invalid JWT token: {}", e.getMessage());
            throw new InvalidRequestException("token", "Invalid or expired token");
        }
    }
}
