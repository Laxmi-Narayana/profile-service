package com.lucke.profile_service.controller;

import com.lucke.profile_service.model.dto.AuthUserDTO;
import com.lucke.profile_service.model.dto.ProfileResponseDTO;
import com.lucke.profile_service.model.request.ProfileRequest;
import com.lucke.profile_service.service.ProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    // CREATE
    @PostMapping("/me")
    public ResponseEntity<ProfileResponseDTO> createProfile(
            @AuthenticationPrincipal AuthUserDTO user,
            @Valid @RequestBody ProfileRequest request) {

        System.out.println("Inside Profile post method: me");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(profileService.createProfile(user.getUserId(), request));
    }

    // GET MY PROFILE
    @GetMapping("/me")
    public ResponseEntity<ProfileResponseDTO> getMyProfile(
            @AuthenticationPrincipal AuthUserDTO user) {

        System.out.println("Inside Profile get method: me");
        return ResponseEntity.ok(profileService.getMyProfile(user.getUserId()));
    }

    // UPDATE
    @PutMapping("/me")
    public ResponseEntity<ProfileResponseDTO> updateProfile(
            @AuthenticationPrincipal AuthUserDTO user,
            @Valid @RequestBody ProfileRequest request) {

        return ResponseEntity.ok(profileService.updateProfile(user.getUserId(), request));
    }

    @DeleteMapping("/me")
    public ResponseEntity<Void> deleteProfile(
            @AuthenticationPrincipal AuthUserDTO user) {

        profileService.deleteProfile(user.getUserId());
        return ResponseEntity.noContent().build();
    }

    // PUBLIC
    @GetMapping("/{userId}")
    public ResponseEntity<ProfileResponseDTO> getPublicProfile(
            @PathVariable String userId) {

        return ResponseEntity.ok(profileService.getPublicProfile(userId));
    }
}