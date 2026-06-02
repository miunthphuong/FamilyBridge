package com.familybridge.authservice.controller;

import com.familybridge.authservice.dto.LoginRequest;
import com.familybridge.authservice.dto.RegisterRequest;
import com.familybridge.authservice.service.AuthService;
import com.familybridge.common.dto.ApiResponse;
import com.familybridge.authservice.dto.AuthTokenResponse;
import com.familybridge.common.entity.User;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthTokenResponse>> register(
            @Valid @RequestBody RegisterRequest request) {

        User user = authService.registerUser(request.getName(), request.getEmail(), request.getPassword());
        String token = authService.generateJwtToken(user.getId(), user.getEmail());

        AuthTokenResponse response = AuthTokenResponse.builder()
                .token(token)
                .userId(user.getId())
                .email(user.getEmail())
                .name(user.getName())
                .expiresIn(900000) // 15 minutes
                .build();

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "User registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthTokenResponse>> login(
            @Valid @RequestBody LoginRequest request) {

        AuthTokenResponse response = authService.login(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(ApiResponse.success(response, "Login successful"));
    }

    @PostMapping("/validate")
    public ResponseEntity<ApiResponse<Object>> validateToken(
            @RequestHeader("Authorization") String authHeader) {

        String token = authHeader.replace("Bearer ", "");
        authService.validateJwtToken(token);

        return ResponseEntity.ok(ApiResponse.success(null, "Token is valid"));
    }

    @GetMapping("/health")
    public ResponseEntity<ApiResponse<Object>> health() {
        return ResponseEntity.ok(ApiResponse.success(null, "Auth service is running"));
    }
}
