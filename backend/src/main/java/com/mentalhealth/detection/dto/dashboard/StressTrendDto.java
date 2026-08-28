package com.mentalhealth.detection.dto.dashboard;

public class StressTrendDto {
    private String date;
    private Double stressScore;
    private String stressCategory;
    private String sentiment;

    public StressTrendDto() {}

    public StressTrendDto(String date, Double stressScore, String stressCategory, String sentiment) {
        this.date = date;
        this.stressScore = stressScore;
        this.stressCategory = stressCategory;
        this.sentiment = sentiment;
    }

    public static StressTrendDtoBuilder builder() {
        return new StressTrendDtoBuilder();
    }

    public static class StressTrendDtoBuilder {
        private String date;
        private Double stressScore;
        private String stressCategory;
        private String sentiment;

        public StressTrendDtoBuilder date(String date) { this.date = date; return this; }
        public StressTrendDtoBuilder stressScore(Double stressScore) { this.stressScore = stressScore; return this; }
        public StressTrendDtoBuilder stressCategory(String stressCategory) { this.stressCategory = stressCategory; return this; }
        public StressTrendDtoBuilder sentiment(String sentiment) { this.sentiment = sentiment; return this; }

        public StressTrendDto build() {
            return new StressTrendDto(date, stressScore, stressCategory, sentiment);
        }
    }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public Double getStressScore() { return stressScore; }
    public void setStressScore(Double stressScore) { this.stressScore = stressScore; }

    public String getStressCategory() { return stressCategory; }
    public void setStressCategory(String stressCategory) { this.stressCategory = stressCategory; }

    public String getSentiment() { return sentiment; }
    public void setSentiment(String sentiment) { this.sentiment = sentiment; }
}
