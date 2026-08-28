package com.mentalhealth.detection.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(length = 255)
    private String avatarUrl;

    private Integer streakCount = 0;

    private LocalDate lastCheckInDate;

    private Boolean hasCompletedBaseline = false;

    private Double baselineStressScore = 0.0;

    @Column(length = 50)
    private String baselineCategory = "UNASSESSED";

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "role")
    private Set<String> roles = new HashSet<>();

    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime updatedAt = LocalDateTime.now();

    public User() {}

    public User(Long id, String username, String email, String password, String fullName, String avatarUrl,
                Integer streakCount, LocalDate lastCheckInDate, Boolean hasCompletedBaseline,
                Double baselineStressScore, String baselineCategory, Set<String> roles,
                LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.fullName = fullName;
        this.avatarUrl = avatarUrl;
        this.streakCount = streakCount != null ? streakCount : 0;
        this.lastCheckInDate = lastCheckInDate;
        this.hasCompletedBaseline = hasCompletedBaseline != null ? hasCompletedBaseline : false;
        this.baselineStressScore = baselineStressScore != null ? baselineStressScore : 0.0;
        this.baselineCategory = baselineCategory != null ? baselineCategory : "UNASSESSED";
        this.roles = roles != null ? roles : new HashSet<>();
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
        this.updatedAt = updatedAt != null ? updatedAt : LocalDateTime.now();
    }

    public static UserBuilder builder() {
        return new UserBuilder();
    }

    public static class UserBuilder {
        private Long id;
        private String username;
        private String email;
        private String password;
        private String fullName;
        private String avatarUrl;
        private Integer streakCount = 0;
        private LocalDate lastCheckInDate;
        private Boolean hasCompletedBaseline = false;
        private Double baselineStressScore = 0.0;
        private String baselineCategory = "UNASSESSED";
        private Set<String> roles = new HashSet<>();
        private LocalDateTime createdAt = LocalDateTime.now();
        private LocalDateTime updatedAt = LocalDateTime.now();

        public UserBuilder id(Long id) { this.id = id; return this; }
        public UserBuilder username(String username) { this.username = username; return this; }
        public UserBuilder email(String email) { this.email = email; return this; }
        public UserBuilder password(String password) { this.password = password; return this; }
        public UserBuilder fullName(String fullName) { this.fullName = fullName; return this; }
        public UserBuilder avatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; return this; }
        public UserBuilder streakCount(Integer streakCount) { this.streakCount = streakCount; return this; }
        public UserBuilder lastCheckInDate(LocalDate lastCheckInDate) { this.lastCheckInDate = lastCheckInDate; return this; }
        public UserBuilder hasCompletedBaseline(Boolean hasCompletedBaseline) { this.hasCompletedBaseline = hasCompletedBaseline; return this; }
        public UserBuilder baselineStressScore(Double baselineStressScore) { this.baselineStressScore = baselineStressScore; return this; }
        public UserBuilder baselineCategory(String baselineCategory) { this.baselineCategory = baselineCategory; return this; }
        public UserBuilder roles(Set<String> roles) { this.roles = roles; return this; }
        public UserBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public UserBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public User build() {
            return new User(id, username, email, password, fullName, avatarUrl, streakCount, lastCheckInDate,
                    hasCompletedBaseline, baselineStressScore, baselineCategory, roles, createdAt, updatedAt);
        }
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public Integer getStreakCount() { return streakCount; }
    public void setStreakCount(Integer streakCount) { this.streakCount = streakCount; }

    public LocalDate getLastCheckInDate() { return lastCheckInDate; }
    public void setLastCheckInDate(LocalDate lastCheckInDate) { this.lastCheckInDate = lastCheckInDate; }

    public Boolean getHasCompletedBaseline() { return hasCompletedBaseline; }
    public void setHasCompletedBaseline(Boolean hasCompletedBaseline) { this.hasCompletedBaseline = hasCompletedBaseline; }

    public Double getBaselineStressScore() { return baselineStressScore; }
    public void setBaselineStressScore(Double baselineStressScore) { this.baselineStressScore = baselineStressScore; }

    public String getBaselineCategory() { return baselineCategory; }
    public void setBaselineCategory(String baselineCategory) { this.baselineCategory = baselineCategory; }

    public Set<String> getRoles() { return roles; }
    public void setRoles(Set<String> roles) { this.roles = roles; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
