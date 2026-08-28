package com.mentalhealth.detection.dto.dashboard;

public class TriggerBreakdownDto {
    private String trigger;
    private Long count;
    private Double percentage;

    public TriggerBreakdownDto() {}

    public TriggerBreakdownDto(String trigger, Long count, Double percentage) {
        this.trigger = trigger;
        this.count = count;
        this.percentage = percentage;
    }

    public static TriggerBreakdownDtoBuilder builder() {
        return new TriggerBreakdownDtoBuilder();
    }

    public static class TriggerBreakdownDtoBuilder {
        private String trigger;
        private Long count;
        private Double percentage;

        public TriggerBreakdownDtoBuilder trigger(String trigger) { this.trigger = trigger; return this; }
        public TriggerBreakdownDtoBuilder count(Long count) { this.count = count; return this; }
        public TriggerBreakdownDtoBuilder percentage(Double percentage) { this.percentage = percentage; return this; }

        public TriggerBreakdownDto build() {
            return new TriggerBreakdownDto(trigger, count, percentage);
        }
    }

    public String getTrigger() { return trigger; }
    public void setTrigger(String trigger) { this.trigger = trigger; }

    public Long getCount() { return count; }
    public void setCount(Long count) { this.count = count; }

    public Double getPercentage() { return percentage; }
    public void setPercentage(Double percentage) { this.percentage = percentage; }
}
