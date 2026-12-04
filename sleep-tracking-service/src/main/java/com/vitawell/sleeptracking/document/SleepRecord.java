package com.vitawell.sleeptracking.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "sleep_records")
public class SleepRecord {

    @Id
    private String id;

    private String userId;

    private LocalDateTime bedTime;

    private LocalDateTime wakeUpTime;

    private Long durationMinutes;

    private String quality;

    private String notes;

    // Constructeur vide
    public SleepRecord() {
    }

    // Getters et Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public LocalDateTime getBedTime() {
        return bedTime;
    }

    public void setBedTime(LocalDateTime bedTime) {
        this.bedTime = bedTime;
    }

    public LocalDateTime getWakeUpTime() {
        return wakeUpTime;
    }

    public void setWakeUpTime(LocalDateTime wakeUpTime) {
        this.wakeUpTime = wakeUpTime;
    }

    public Long getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Long durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getQuality() {
        return quality;
    }

    public void setQuality(String quality) {
        this.quality = quality;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
