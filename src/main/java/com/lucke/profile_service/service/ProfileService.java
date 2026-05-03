package com.lucke.profile_service.service;

import com.lucke.profile_service.model.dto.ProfileResponseDTO;
import com.lucke.profile_service.model.request.ProfileRequest;

public interface ProfileService {
    ProfileResponseDTO createProfile(String userId, ProfileRequest request);
    ProfileResponseDTO getMyProfile(String userId);
    ProfileResponseDTO updateProfile(String userId, ProfileRequest request);
    void deleteProfile(String userId);
    ProfileResponseDTO getPublicProfile(String userId);
}