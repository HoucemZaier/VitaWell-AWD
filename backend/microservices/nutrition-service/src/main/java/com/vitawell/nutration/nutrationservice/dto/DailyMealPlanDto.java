package com.vitawell.nutration.nutrationservice.dto;

import com.vitawell.nutration.nutrationservice.document.MealType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.Map;

public class DailyMealPlanDto {

    @NotBlank(message = "Day of week or day identifier is required (e.g. MONDAY or Day 1)")
    private String dayOfWeek;

    @NotNull(message = "Meals organized by meal type are required")
    private Map<MealType, List<String>> mealsByType;

    private String notes;

    public DailyMealPlanDto() {
    }

    public DailyMealPlanDto(String dayOfWeek, Map<MealType, List<String>> mealsByType, String notes) {
        this.dayOfWeek = dayOfWeek;
        this.mealsByType = mealsByType;
        this.notes = notes;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public Map<MealType, List<String>> getMealsByType() {
        return mealsByType;
    }

    public void setMealsByType(Map<MealType, List<String>> mealsByType) {
        this.mealsByType = mealsByType;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
