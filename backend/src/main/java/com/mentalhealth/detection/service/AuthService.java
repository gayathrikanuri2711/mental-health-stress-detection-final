package com.mentalhealth.detection.service;

import com.mentalhealth.detection.dto.auth.*;
import com.mentalhealth.detection.entity.NotificationSetting;
import com.mentalhealth.detection.entity.User;
import com.mentalhealth.detection.repository.NotificationSettingRepository;
import com.mentalhealth.detection.repository.UserRepository;
import com.mentalhealth.detection.security.jwt.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private NotificationSettingRepository notificationSettingRepository;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtUtils jwtUtils;

    @Transactional
    public JwtResponse registerUser(SignupRequest signupRequest) {
        if (userRepository.existsByUsername(signupRequest.getUsername())) {
            throw new IllegalArgumentException("Error: Username is already taken!");
        }

        if (userRepository.existsByEmail(signupRequest.getEmail())) {
            throw new IllegalArgumentException("Error: Email is already in use!");
        }

        // Create new user's account
        User user = User.builder()
                .username(signupRequest.getUsername())
                .email(signupRequest.getEmail())
                .password(encoder.encode(signupRequest.getPassword()))
                .fullName(signupRequest.getFullName())
                .streakCount(1)
                .lastCheckInDate(LocalDate.now())
                .hasCompletedBaseline(false)
                .baselineStressScore(0.0)
                .baselineCategory("UNASSESSED")
                .roles(Collections.singleton("ROLE_USER"))
                .build();

        user = userRepository.save(user);

        // Create default notification settings
        NotificationSetting settings = NotificationSetting.builder()
                .user(user)
                .enableDailyReminders(true)
                .reminderTime("09:00")
                .enablePushNotifications(true)
                .enableStreakAlerts(true)
                .enableAffirmations(true)
                .build();
        notificationSettingRepository.save(settings);

        // Authenticate and issue JWT
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(signupRequest.getUsername(), signupRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        return buildJwtResponse(user, jwt);
    }

    public JwtResponse authenticateUser(LoginRequest loginRequest) {
        // Find by username or email
        String identifier = loginRequest.getUsername();
        User user = userRepository.findByUsername(identifier)
                .or(() -> userRepository.findByEmail(identifier))
                .orElseThrow(() -> new UsernameNotFoundException("Invalid username or password"));

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(user.getUsername(), loginRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);

        // Update streak logic
        updateStreak(user);

        return buildJwtResponse(user, jwt);
    }

    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new IllegalStateException("No authenticated user in context");
        }
        String username = authentication.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }

    public UserProfileResponse getCurrentUserProfile() {
        User user = getCurrentUser();
        return UserProfileResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .avatarUrl(user.getAvatarUrl())
                .streakCount(user.getStreakCount())
                .lastCheckInDate(user.getLastCheckInDate())
                .hasCompletedBaseline(user.getHasCompletedBaseline())
                .baselineStressScore(user.getBaselineStressScore())
                .baselineCategory(user.getBaselineCategory())
                .roles(new ArrayList<>(user.getRoles()))
                .createdAt(user.getCreatedAt())
                .build();
    }

    @Transactional
    public UserProfileResponse updateUserProfile(UpdateProfileRequest request) {
        User user = getCurrentUser();
        if (request.getFullName() != null && !request.getFullName().isBlank()) {
            user.setFullName(request.getFullName());
        }
        if (request.getAvatarUrl() != null) {
            user.setAvatarUrl(request.getAvatarUrl());
        }
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            user.setPassword(encoder.encode(request.getPassword()));
        }
        user = userRepository.save(user);
        return getCurrentUserProfile();
    }

    @Transactional
    public void updateStreak(User user) {
        LocalDate today = LocalDate.now();
        LocalDate lastCheckIn = user.getLastCheckInDate();

        if (lastCheckIn == null) {
            user.setStreakCount(1);
            user.setLastCheckInDate(today);
        } else if (lastCheckIn.equals(today.minusDays(1))) {
            // Consecutive day
            user.setStreakCount(user.getStreakCount() + 1);
            user.setLastCheckInDate(today);
        } else if (lastCheckIn.isBefore(today.minusDays(1))) {
            // Streak broken
            user.setStreakCount(1);
            user.setLastCheckInDate(today);
        }
        // If checked in today already, streak remains unchanged
        userRepository.save(user);
    }

    private JwtResponse buildJwtResponse(User user, String jwt) {
        return JwtResponse.builder()
                .token(jwt)
                .type("Bearer")
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .avatarUrl(user.getAvatarUrl())
                .streakCount(user.getStreakCount())
                .hasCompletedBaseline(user.getHasCompletedBaseline())
                .baselineStressScore(user.getBaselineStressScore())
                .baselineCategory(user.getBaselineCategory())
                .roles(new ArrayList<>(user.getRoles()))
                .build();
    }
}
