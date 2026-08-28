package com.mentalhealth.detection.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "stress_logs")
public class StressLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private Double stressScore; // 0 to 100

    @Column(nullable = false, length = 50)
    private String stressCategory; // LOW, MODERATE, HIGH, SEVERE

    @Column(nullable = false, length = 30)
    private String sentiment; // POSITIVE, NEUTRAL, NEGATIVE

    @Column(length = 100)
    private String triggerCategory;

    @Column(nullable = false, length = 50)
    private String source; // CHAT, QUESTIONNAIRE, MANUAL_CHECKIN, COPING_EXERCISE

    @Column(length = 255)
    private String notes;

    private LocalDateTime loggedAt = LocalDateTime.now();

    public StressLog() {}

    public StressLog(Long id, User user, Double stressScore, String stressCategory,
                     String sentiment, String triggerCategory, String source,
                     String notes, LocalDateTime loggedAt) {
        this.id = id;
        this.user = user;
        this.stressScore = stressScore;
        this.stressCategory = stressCategory;
        this.sentiment = sentiment;
        this.triggerCategory = triggerCategory;
        this.source = source;
        this.notes = notes;
        this.loggedAt = loggedAt != null ? loggedAt : LocalDateTime.now();
    }

    public static StressLogBuilder builder() {
        return new StressLogBuilder();
    }

    public static class StressLogBuilder {
        private Long id;
        private User user;
        private Double stressScore;
        private String stressCategory;
        private String sentiment;
        private String triggerCategory;
        private String source;
        private String notes;
        private LocalDateTime loggedAt = LocalDateTime.now();

        public StressLogBuilder id(Long id) { this.id = id; return this; }
        public StressLogBuilder user(User user) { this.user = user; return this; }
        public StressLogBuilder stressScore(Double stressScore) { this.stressScore = stressScore; return this; }
        public StressLogBuilder stressCategory(String stressCategory) { this.stressCategory = stressCategory; return this; }
        public StressLogBuilder sentiment(String sentiment) { this.sentiment = sentiment; return this; }
        public StressLogBuilder triggerCategory(String triggerCategory) { this.triggerCategory = triggerCategory; return this; }
        public StressLogBuilder source(String source) { this.source = source; return this; }
        public StressLogBuilder notes(String notes) { this.notes = notes; return this; }
        public StressLogBuilder loggedAt(LocalDateTime loggedAt) { this.loggedAt = loggedAt; return this; }

        public StressLog build() {
            return new StressLog(id, user, stressScore, stressCategory, sentiment, triggerCategory, source, notes, loggedAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Double getStressScore() { return stressScore; }
    public void setStressScore(Double stressScore) { this.stressScore = stressScore; }

    public String getStressCategory() { return stressCategory; }
    public void setStressCategory(String stressCategory) { this.stressCategory = stressCategory; }

    public String getSentiment() { return sentiment; }
    public void setSentiment(String sentiment) { this.sentiment = sentiment; }

    public String getTriggerCategory() { return triggerCategory; }
    public void setTriggerCategory(String triggerCategory) { this.triggerCategory = triggerCategory; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public LocalDateTime getLoggedAt() { return loggedAt; }
    public void setLoggedAt(LocalDateTime loggedAt) { this.loggedAt = loggedAt; }
}
