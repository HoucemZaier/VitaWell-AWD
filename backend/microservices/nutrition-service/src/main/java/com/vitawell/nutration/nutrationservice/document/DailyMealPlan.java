package com.vitawell.nutration.nutrationservice.document;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class DailyMealPlan {

    private String dayOfWeek;
    private Map<MealType, List<String>> mealsByType = new EnumMap<>(MealType.class);
    private String notes;

    public DailyMealPlan() {
    }

    public DailyMealPlan(String dayOfWeek, Map<MealType, List<String>> mealsByType, String notes) {
        this.dayOfWeek = dayOfWeek;
        this.mealsByType = mealsByType != null ? mealsByType : new EnumMap<>(MealType.class);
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
