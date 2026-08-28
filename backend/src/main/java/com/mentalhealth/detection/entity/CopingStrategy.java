package com.mentalhealth.detection.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "coping_strategies")
public class CopingStrategy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, length = 50)
    private String category; // BREATHING, GROUNDING, COGNITIVE, PHYSICAL, MINDFULNESS, CRISIS

    @Column(nullable = false, length = 50)
    private String targetStressLevel; // LOW, MODERATE, HIGH, SEVERE, ALL

    @Column(nullable = false)
    private Integer durationMinutes;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String instructions;

    @Column(length = 50)
    private String iconName = "Activity";

    @Column(length = 50)
    private String colorScheme = "blue";

    private Boolean isInteractive = false;

    @Column(length = 50)
    private String interactiveToolType; // BREATHING_478, GROUNDING_54321, SOUNDSCAPE, EMERGENCY_SOS

    public CopingStrategy() {}

    public CopingStrategy(Long id, String title, String category, String targetStressLevel,
                          Integer durationMinutes, String description, String instructions,
                          String iconName, String colorScheme, Boolean isInteractive, String interactiveToolType) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.targetStressLevel = targetStressLevel;
        this.durationMinutes = durationMinutes;
        this.description = description;
        this.instructions = instructions;
        this.iconName = iconName != null ? iconName : "Activity";
        this.colorScheme = colorScheme != null ? colorScheme : "blue";
        this.isInteractive = isInteractive != null ? isInteractive : false;
        this.interactiveToolType = interactiveToolType;
    }

    public static CopingStrategyBuilder builder() {
        return new CopingStrategyBuilder();
    }

    public static class CopingStrategyBuilder {
        private Long id;
        private String title;
        private String category;
        private String targetStressLevel;
        private Integer durationMinutes;
        private String description;
        private String instructions;
        private String iconName = "Activity";
        private String colorScheme = "blue";
        private Boolean isInteractive = false;
        private String interactiveToolType;

        public CopingStrategyBuilder id(Long id) { this.id = id; return this; }
        public CopingStrategyBuilder title(String title) { this.title = title; return this; }
        public CopingStrategyBuilder category(String category) { this.category = category; return this; }
        public CopingStrategyBuilder targetStressLevel(String targetStressLevel) { this.targetStressLevel = targetStressLevel; return this; }
        public CopingStrategyBuilder durationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; return this; }
        public CopingStrategyBuilder description(String description) { this.description = description; return this; }
        public CopingStrategyBuilder instructions(String instructions) { this.instructions = instructions; return this; }
        public CopingStrategyBuilder iconName(String iconName) { this.iconName = iconName; return this; }
        public CopingStrategyBuilder colorScheme(String colorScheme) { this.colorScheme = colorScheme; return this; }
        public CopingStrategyBuilder isInteractive(Boolean isInteractive) { this.isInteractive = isInteractive; return this; }
        public CopingStrategyBuilder interactiveToolType(String interactiveToolType) { this.interactiveToolType = interactiveToolType; return this; }

        public CopingStrategy build() {
            return new CopingStrategy(id, title, category, targetStressLevel, durationMinutes, description, instructions, iconName, colorScheme, isInteractive, interactiveToolType);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getTargetStressLevel() { return targetStressLevel; }
    public void setTargetStressLevel(String targetStressLevel) { this.targetStressLevel = targetStressLevel; }

    public Integer getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }

    public String getIconName() { return iconName; }
    public void setIconName(String iconName) { this.iconName = iconName; }

    public String getColorScheme() { return colorScheme; }
    public void setColorScheme(String colorScheme) { this.colorScheme = colorScheme; }

    public Boolean getIsInteractive() { return isInteractive; }
    public void setIsInteractive(Boolean isInteractive) { this.isInteractive = isInteractive; }

    public String getInteractiveToolType() { return interactiveToolType; }
    public void setInteractiveToolType(String interactiveToolType) { this.interactiveToolType = interactiveToolType; }
}
