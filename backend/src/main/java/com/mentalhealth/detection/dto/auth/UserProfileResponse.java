package com.mentalhealth.detection.dto.auth;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class UserProfileResponse {
    private Long id;
    private String username;
    private String email;
    private String fullName;
    private String avatarUrl;
    private Integer streakCount;
    private LocalDate lastCheckInDate;
    private Boolean hasCompletedBaseline;
    private Double baselineStressScore;
    private String baselineCategory;
    private List<String> roles;
    private LocalDateTime createdAt;

    public UserProfileResponse() {}

    public UserProfileResponse(Long id, String username, String email, String fullName, String avatarUrl,
                               Integer streakCount, LocalDate lastCheckInDate, Boolean hasCompletedBaseline,
                               Double baselineStressScore, String baselineCategory, List<String> roles,
                               LocalDateTime createdAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.fullName = fullName;
        this.avatarUrl = avatarUrl;
        this.streakCount = streakCount;
        this.lastCheckInDate = lastCheckInDate;
        this.hasCompletedBaseline = hasCompletedBaseline;
        this.baselineStressScore = baselineStressScore;
        this.baselineCategory = baselineCategory;
        this.roles = roles;
        this.createdAt = createdAt;
    }

    public static UserProfileResponseBuilder builder() {
        return new UserProfileResponseBuilder();
    }

    public static class UserProfileResponseBuilder {
        private Long id;
        private String username;
        private String email;
        private String fullName;
        private String avatarUrl;
        private Integer streakCount;
        private LocalDate lastCheckInDate;
        private Boolean hasCompletedBaseline;
        private Double baselineStressScore;
        private String baselineCategory;
        private List<String> roles;
        private LocalDateTime createdAt;

        public UserProfileResponseBuilder id(Long id) { this.id = id; return this; }
        public UserProfileResponseBuilder username(String username) { this.username = username; return this; }
        public UserProfileResponseBuilder email(String email) { this.email = email; return this; }
        public UserProfileResponseBuilder fullName(String fullName) { this.fullName = fullName; return this; }
        public UserProfileResponseBuilder avatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; return this; }
        public UserProfileResponseBuilder streakCount(Integer streakCount) { this.streakCount = streakCount; return this; }
        public UserProfileResponseBuilder lastCheckInDate(LocalDate lastCheckInDate) { this.lastCheckInDate = lastCheckInDate; return this; }
        public UserProfileResponseBuilder hasCompletedBaseline(Boolean hasCompletedBaseline) { this.hasCompletedBaseline = hasCompletedBaseline; return this; }
        public UserProfileResponseBuilder baselineStressScore(Double baselineStressScore) { this.baselineStressScore = baselineStressScore; return this; }
        public UserProfileResponseBuilder baselineCategory(String baselineCategory) { this.baselineCategory = baselineCategory; return this; }
        public UserProfileResponseBuilder roles(List<String> roles) { this.roles = roles; return this; }
        public UserProfileResponseBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public UserProfileResponse build() {
            return new UserProfileResponse(id, username, email, fullName, avatarUrl, streakCount, lastCheckInDate, hasCompletedBaseline, baselineStressScore, baselineCategory, roles, createdAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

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

    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> roles) { this.roles = roles; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
