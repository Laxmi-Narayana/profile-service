package com.lucke.profile_service.service.impl;

import com.lucke.profile_service.exception.ProfileAlreadyExistsException;
import com.lucke.profile_service.exception.ProfileNotFoundException;
import com.lucke.profile_service.model.dto.ProfileResponseDTO;
import com.lucke.profile_service.model.entity.UserProfile;
import com.lucke.profile_service.model.request.ProfileRequest;
import com.lucke.profile_service.repository.UserProfileRepository;
import com.lucke.profile_service.service.ProfileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

    private final UserProfileRepository repository;

    // ===================== CREATE =====================
    @Override
    public ProfileResponseDTO createProfile(String userId, ProfileRequest request) {

        if (repository.existsByUserId(userId)) {
            throw new ProfileAlreadyExistsException("Profile already exists for this user");
        }

        UserProfile profile = new UserProfile();
        profile.setUserId(userId);
        mapRequestToEntity(request, profile);

        return toResponse(repository.save(profile));
    }

    // ===================== GET MY PROFILE =====================
    @Override
    public ProfileResponseDTO getMyProfile(String userId) {
        return toResponse(findByUserId(userId));
    }

    // ===================== UPDATE =====================
    @Override
    public ProfileResponseDTO updateProfile(String userId, ProfileRequest request) {
        UserProfile profile = findByUserId(userId);
        mapRequestToEntity(request, profile);
        return toResponse(repository.save(profile));
    }

    // ===================== DELETE =====================
    @Override
    public void deleteProfile(String userId) {
        UserProfile profile = findByUserId(userId);
        repository.delete(profile);
    }

    // ===================== PUBLIC PROFILE =====================
    @Override
    public ProfileResponseDTO getPublicProfile(String userId) {
        UserProfile profile = repository.findByUserId(userId)
                .orElseThrow(() -> new ProfileNotFoundException("Profile not found"));

        // only expose public fields
        return ProfileResponseDTO.builder()
                .userId(profile.getUserId())
                .displayName(profile.getDisplayName())
                .bio(profile.getBio())
                .profilePictureUrl(profile.getProfilePictureUrl())
                .build();
    }

    // ===================== HELPERS =====================
    private UserProfile findByUserId(String userId) {
        return repository.findByUserId(userId)
                .orElseThrow(() -> new ProfileNotFoundException("Profile not found"));
    }

    private void mapRequestToEntity(ProfileRequest request, UserProfile profile) {
        if (request.getDisplayName() != null)      profile.setDisplayName(request.getDisplayName());
        if (request.getFirstName() != null)         profile.setFirstName(request.getFirstName());
        if (request.getMiddleName() != null)        profile.setMiddleName(request.getMiddleName());
        if (request.getLastName() != null)          profile.setLastName(request.getLastName());
        if (request.getPhoneNumber() != null)       profile.setPhoneNumber(request.getPhoneNumber());
        if (request.getProfilePictureUrl() != null) profile.setProfilePictureUrl(request.getProfilePictureUrl());
        if (request.getBio() != null)               profile.setBio(request.getBio());
        if (request.getDateOfBirth() != null)       profile.setDateOfBirth(request.getDateOfBirth());
        if (request.getGender() != null)            profile.setGender(request.getGender());
        if (request.getCountry() != null)           profile.setCountry(request.getCountry());
        if (request.getState() != null)             profile.setState(request.getState());
        if (request.getPincode() != null)           profile.setPincode(request.getPincode());
        if (request.getPreferences() != null)       profile.setPreferences(request.getPreferences());
    }

    private ProfileResponseDTO toResponse(UserProfile profile) {
        return ProfileResponseDTO.builder()
                .userId(profile.getUserId())
                .displayName(profile.getDisplayName())
                .firstName(profile.getFirstName())
                .middleName(profile.getMiddleName())
                .lastName(profile.getLastName())
                .phoneNumber(profile.getPhoneNumber())
                .profilePictureUrl(profile.getProfilePictureUrl())
                .bio(profile.getBio())
                .dateOfBirth(profile.getDateOfBirth())
                .gender(profile.getGender())
                .country(profile.getCountry())
                .state(profile.getState())
                .pincode(profile.getPincode())
                .preferences(profile.getPreferences())
                .createdAt(profile.getCreatedAt())
                .updatedAt(profile.getUpdatedAt())
                .build();
    }
}