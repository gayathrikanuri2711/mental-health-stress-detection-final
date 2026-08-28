package com.mentalhealth.detection.dto.auth;

public class UpdateProfileRequest {
    private String fullName;
    private String avatarUrl;
    private String password;

    public UpdateProfileRequest() {}

    public UpdateProfileRequest(String fullName, String avatarUrl, String password) {
        this.fullName = fullName;
        this.avatarUrl = avatarUrl;
        this.password = password;
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
