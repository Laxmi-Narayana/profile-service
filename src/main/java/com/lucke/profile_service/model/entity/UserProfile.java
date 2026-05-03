package com.lucke.profile_service.model.entity;

import com.lucke.profile_service.enums.Gender;
import io.hypersistence.utils.hibernate.type.json.JsonBinaryType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Type;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(
        name = "user_profile",
        indexes = {
                @Index(name = "idx_user_id", columnList = "user_id"),
                @Index(name = "idx_last_name", columnList = "last_name")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class UserProfile {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "user_id", nullable = false, unique = true)
    private String userId;

    private String displayName;
    private String firstName;
    private String middleName;
    private String lastName;

    private String phoneNumber;
    private String profilePictureUrl;
    private String bio;

    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private String country;
    private String state;
    private String pincode;

    @Type(JsonBinaryType.class)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> preferences;

    private Instant createdAt;
    private Instant updatedAt;

    @PrePersist
    public void onCreate() { this.createdAt = Instant.now(); this.updatedAt = Instant.now(); }

    @PreUpdate
    public void onUpdate() { this.updatedAt = Instant.now(); }
}