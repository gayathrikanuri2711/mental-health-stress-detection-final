package com.mentalhealth.detection.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "coping_logs")
public class CopingLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "strategy_id", nullable = false)
    private CopingStrategy strategy;

    @Column(nullable = false)
    private Integer preStressRating; // 1 to 10

    @Column(nullable = false)
    private Integer postStressRating; // 1 to 10

    private Integer durationSeconds = 0;

    @Column(columnDefinition = "TEXT")
    private String notes;

    private LocalDateTime completedAt = LocalDateTime.now();

    public CopingLog() {}

    public CopingLog(Long id, User user, CopingStrategy strategy, Integer preStressRating,
                     Integer postStressRating, Integer durationSeconds, String notes,
                     LocalDateTime completedAt) {
        this.id = id;
        this.user = user;
        this.strategy = strategy;
        this.preStressRating = preStressRating;
        this.postStressRating = postStressRating;
        this.durationSeconds = durationSeconds != null ? durationSeconds : 0;
        this.notes = notes;
        this.completedAt = completedAt != null ? completedAt : LocalDateTime.now();
    }

    public static CopingLogBuilder builder() {
        return new CopingLogBuilder();
    }

    public static class CopingLogBuilder {
        private Long id;
        private User user;
        private CopingStrategy strategy;
        private Integer preStressRating;
        private Integer postStressRating;
        private Integer durationSeconds = 0;
        private String notes;
        private LocalDateTime completedAt = LocalDateTime.now();

        public CopingLogBuilder id(Long id) { this.id = id; return this; }
        public CopingLogBuilder user(User user) { this.user = user; return this; }
        public CopingLogBuilder strategy(CopingStrategy strategy) { this.strategy = strategy; return this; }
        public CopingLogBuilder preStressRating(Integer preStressRating) { this.preStressRating = preStressRating; return this; }
        public CopingLogBuilder postStressRating(Integer postStressRating) { this.postStressRating = postStressRating; return this; }
        public CopingLogBuilder durationSeconds(Integer durationSeconds) { this.durationSeconds = durationSeconds; return this; }
        public CopingLogBuilder notes(String notes) { this.notes = notes; return this; }
        public CopingLogBuilder completedAt(LocalDateTime completedAt) { this.completedAt = completedAt; return this; }

        public CopingLog build() {
            return new CopingLog(id, user, strategy, preStressRating, postStressRating, durationSeconds, notes, completedAt);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public CopingStrategy getStrategy() { return strategy; }
    public void setStrategy(CopingStrategy strategy) { this.strategy = strategy; }

    public Integer getPreStressRating() { return preStressRating; }
    public void setPreStressRating(Integer preStressRating) { this.preStressRating = preStressRating; }

    public Integer getPostStressRating() { return postStressRating; }
    public void setPostStressRating(Integer postStressRating) { this.postStressRating = postStressRating; }

    public Integer getDurationSeconds() { return durationSeconds; }
    public void setDurationSeconds(Integer durationSeconds) { this.durationSeconds = durationSeconds; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
}
