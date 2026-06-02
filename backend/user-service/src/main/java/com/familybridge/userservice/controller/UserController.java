package com.familybridge.userservice.controller;

import com.familybridge.common.dto.ApiResponse;
import com.familybridge.userservice.dto.UserProfileDTO;
import com.familybridge.userservice.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(name = "User Management", description = "User profile management endpoints")
public class UserController {

    private final UserService userService;

    @GetMapping("/{userId}")
    @Operation(summary = "Get user profile", description = "Retrieve user profile by ID")
    public ResponseEntity<ApiResponse<UserProfileDTO>> getUserProfile(
            @PathVariable UUID userId) {

        UserProfileDTO profile = userService.getUserProfile(userId);
        return ResponseEntity.ok(ApiResponse.success(profile, "User profile retrieved"));
    }

    @PutMapping("/{userId}")
    @Operation(summary = "Update user profile", description = "Update user profile information")
    public ResponseEntity<ApiResponse<UserProfileDTO>> updateUserProfile(
            @PathVariable UUID userId,
            @Valid @RequestBody UserProfileDTO updateRequest) {

        UserProfileDTO profile = userService.updateUserProfile(userId, updateRequest);
        return ResponseEntity.ok(ApiResponse.success(profile, "User profile updated"));
    }

    @GetMapping
    @Operation(summary = "List all users", description = "Get paginated list of active users")
    public ResponseEntity<ApiResponse<Page<UserProfileDTO>>> getAllUsers(
            Pageable pageable) {

        Page<UserProfileDTO> users = userService.getAllUsers(pageable);
        return ResponseEntity.ok(ApiResponse.success(users, "Users retrieved"));
    }

    @DeleteMapping("/{userId}")
    @Operation(summary = "Deactivate user", description = "Deactivate a user account")
    public ResponseEntity<ApiResponse<Object>> deactivateUser(
            @PathVariable UUID userId) {

        userService.deactivateUser(userId);
        return ResponseEntity.ok(ApiResponse.success(null, "User deactivated successfully"));
    }

    @GetMapping("/health")
    @Operation(summary = "Health check", description = "Check if user service is running")
    public ResponseEntity<ApiResponse<Object>> health() {
        return ResponseEntity.ok(ApiResponse.success(null, "User service is running"));
    }
}
