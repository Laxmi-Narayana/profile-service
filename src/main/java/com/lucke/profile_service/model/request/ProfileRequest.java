package com.lucke.profile_service.model.request;

import com.lucke.profile_service.enums.Gender;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.Map;

@Data
@Builder
public class ProfileRequest {

    @Size(max = 50)
    private String displayName;

    @Size(max = 50)
    private String firstName;

    @Size(max = 50)
    private String middleName;

    @Size(max = 50)
    private String lastName;

    @Pattern(regexp = "^\\+?[0-9]{7,15}$", message = "Invalid phone number")
    private String phoneNumber;

    private String profilePictureUrl;

    @Size(max = 300)
    private String bio;

    private LocalDate dateOfBirth;

    private Gender gender;

    private String country;
    private String state;
    private String pincode;

    private Map<String, Object> preferences;
}