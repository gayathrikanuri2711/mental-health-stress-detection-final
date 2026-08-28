package com.mentalhealth.detection.dto.auth;

import java.util.List;

public class JwtResponse {
    private String token;
    private String type = "Bearer";
    private Long id;
    private String username;
    private String email;
    private String fullName;
    private String avatarUrl;
    private Integer streakCount;
    private Boolean hasCompletedBaseline;
    private Double baselineStressScore;
    private String baselineCategory;
    private List<String> roles;

    public JwtResponse() {}

    public JwtResponse(String token, String type, Long id, String username, String email, String fullName,
                       String avatarUrl, Integer streakCount, Boolean hasCompletedBaseline,
                       Double baselineStressScore, String baselineCategory, List<String> roles) {
        this.token = token;
        this.type = type != null ? type : "Bearer";
        this.id = id;
        this.username = username;
        this.email = email;
        this.fullName = fullName;
        this.avatarUrl = avatarUrl;
        this.streakCount = streakCount;
        this.hasCompletedBaseline = hasCompletedBaseline;
        this.baselineStressScore = baselineStressScore;
        this.baselineCategory = baselineCategory;
        this.roles = roles;
    }

    public static JwtResponseBuilder builder() {
        return new JwtResponseBuilder();
    }

    public static class JwtResponseBuilder {
        private String token;
        private String type = "Bearer";
        private Long id;
        private String username;
        private String email;
        private String fullName;
        private String avatarUrl;
        private Integer streakCount;
        private Boolean hasCompletedBaseline;
        private Double baselineStressScore;
        private String baselineCategory;
        private List<String> roles;

        public JwtResponseBuilder token(String token) { this.token = token; return this; }
        public JwtResponseBuilder type(String type) { this.type = type; return this; }
        public JwtResponseBuilder id(Long id) { this.id = id; return this; }
        public JwtResponseBuilder username(String username) { this.username = username; return this; }
        public JwtResponseBuilder email(String email) { this.email = email; return this; }
        public JwtResponseBuilder fullName(String fullName) { this.fullName = fullName; return this; }
        public JwtResponseBuilder avatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; return this; }
        public JwtResponseBuilder streakCount(Integer streakCount) { this.streakCount = streakCount; return this; }
        public JwtResponseBuilder hasCompletedBaseline(Boolean hasCompletedBaseline) { this.hasCompletedBaseline = hasCompletedBaseline; return this; }
        public JwtResponseBuilder baselineStressScore(Double baselineStressScore) { this.baselineStressScore = baselineStressScore; return this; }
        public JwtResponseBuilder baselineCategory(String baselineCategory) { this.baselineCategory = baselineCategory; return this; }
        public JwtResponseBuilder roles(List<String> roles) { this.roles = roles; return this; }

        public JwtResponse build() {
            return new JwtResponse(token, type, id, username, email, fullName, avatarUrl, streakCount, hasCompletedBaseline, baselineStressScore, baselineCategory, roles);
        }
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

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

    public Boolean getHasCompletedBaseline() { return hasCompletedBaseline; }
    public void setHasCompletedBaseline(Boolean hasCompletedBaseline) { this.hasCompletedBaseline = hasCompletedBaseline; }

    public Double getBaselineStressScore() { return baselineStressScore; }
    public void setBaselineStressScore(Double baselineStressScore) { this.baselineStressScore = baselineStressScore; }

    public String getBaselineCategory() { return baselineCategory; }
    public void setBaselineCategory(String baselineCategory) { this.baselineCategory = baselineCategory; }

    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> roles) { this.roles = roles; }
}
