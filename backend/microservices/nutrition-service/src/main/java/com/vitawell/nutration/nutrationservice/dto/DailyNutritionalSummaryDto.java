package com.vitawell.nutration.nutrationservice.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class DailyNutritionalSummaryDto {

    private String userId;
    private LocalDate date;
    private int mealCount;
    private BigDecimal totalCalories;
    private BigDecimal totalProteins;
    private BigDecimal totalCarbohydrates;
    private BigDecimal totalFats;
    private List<MealResponseDto> meals;

    public DailyNutritionalSummaryDto() {
    }

    public DailyNutritionalSummaryDto(String userId, LocalDate date, int mealCount,
                                      BigDecimal totalCalories, BigDecimal totalProteins,
                                      BigDecimal totalCarbohydrates, BigDecimal totalFats,
                                      List<MealResponseDto> meals) {
        this.userId = userId;
        this.date = date;
        this.mealCount = mealCount;
        this.totalCalories = totalCalories;
        this.totalProteins = totalProteins;
        this.totalCarbohydrates = totalCarbohydrates;
        this.totalFats = totalFats;
        this.meals = meals;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getMealCount() {
        return mealCount;
    }

    public void setMealCount(int mealCount) {
        this.mealCount = mealCount;
    }

    public BigDecimal getTotalCalories() {
        return totalCalories;
    }

    public void setTotalCalories(BigDecimal totalCalories) {
        this.totalCalories = totalCalories;
    }

    public BigDecimal getTotalProteins() {
        return totalProteins;
    }

    public void setTotalProteins(BigDecimal totalProteins) {
        this.totalProteins = totalProteins;
    }

    public BigDecimal getTotalCarbohydrates() {
        return totalCarbohydrates;
    }

    public void setTotalCarbohydrates(BigDecimal totalCarbohydrates) {
        this.totalCarbohydrates = totalCarbohydrates;
    }

    public BigDecimal getTotalFats() {
        return totalFats;
    }

    public void setTotalFats(BigDecimal totalFats) {
        this.totalFats = totalFats;
    }

    public List<MealResponseDto> getMeals() {
        return meals;
    }

    public void setMeals(List<MealResponseDto> meals) {
        this.meals = meals;
    }
}
