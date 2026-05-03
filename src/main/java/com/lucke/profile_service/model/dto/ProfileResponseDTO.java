package com.lucke.profile_service.model.dto;

import com.lucke.profile_service.enums.Gender;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Map;

@Data
@Builder
public class ProfileResponseDTO {
    private String userId;
    private String displayName;
    private String firstName;
    private String middleName;
    private String lastName;
    private String phoneNumber;
    private String profilePictureUrl;
    private String bio;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String country;
    private String state;
    private String pincode;
    private Map<String, Object> preferences;
    private Instant createdAt;
    private Instant updatedAt;
}