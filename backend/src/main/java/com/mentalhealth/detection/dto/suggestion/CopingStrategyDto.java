package com.mentalhealth.detection.dto.suggestion;

public class CopingStrategyDto {
    private Long id;
    private String title;
    private String category;
    private String targetStressLevel;
    private Integer durationMinutes;
    private String description;
    private String instructions;
    private String iconName;
    private String colorScheme;
    private Boolean isInteractive;
    private String interactiveToolType;

    public CopingStrategyDto() {}

    public CopingStrategyDto(Long id, String title, String category, String targetStressLevel,
                             Integer durationMinutes, String description, String instructions,
                             String iconName, String colorScheme, Boolean isInteractive, String interactiveToolType) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.targetStressLevel = targetStressLevel;
        this.durationMinutes = durationMinutes;
        this.description = description;
        this.instructions = instructions;
        this.iconName = iconName;
        this.colorScheme = colorScheme;
        this.isInteractive = isInteractive;
        this.interactiveToolType = interactiveToolType;
    }

    public static CopingStrategyDtoBuilder builder() {
        return new CopingStrategyDtoBuilder();
    }

    public static class CopingStrategyDtoBuilder {
        private Long id;
        private String title;
        private String category;
        private String targetStressLevel;
        private Integer durationMinutes;
        private String description;
        private String instructions;
        private String iconName;
        private String colorScheme;
        private Boolean isInteractive;
        private String interactiveToolType;

        public CopingStrategyDtoBuilder id(Long id) { this.id = id; return this; }
        public CopingStrategyDtoBuilder title(String title) { this.title = title; return this; }
        public CopingStrategyDtoBuilder category(String category) { this.category = category; return this; }
        public CopingStrategyDtoBuilder targetStressLevel(String targetStressLevel) { this.targetStressLevel = targetStressLevel; return this; }
        public CopingStrategyDtoBuilder durationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; return this; }
        public CopingStrategyDtoBuilder description(String description) { this.description = description; return this; }
        public CopingStrategyDtoBuilder instructions(String instructions) { this.instructions = instructions; return this; }
        public CopingStrategyDtoBuilder iconName(String iconName) { this.iconName = iconName; return this; }
        public CopingStrategyDtoBuilder colorScheme(String colorScheme) { this.colorScheme = colorScheme; return this; }
        public CopingStrategyDtoBuilder isInteractive(Boolean isInteractive) { this.isInteractive = isInteractive; return this; }
        public CopingStrategyDtoBuilder interactiveToolType(String interactiveToolType) { this.interactiveToolType = interactiveToolType; return this; }

        public CopingStrategyDto build() {
            return new CopingStrategyDto(id, title, category, targetStressLevel, durationMinutes, description, instructions, iconName, colorScheme, isInteractive, interactiveToolType);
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
