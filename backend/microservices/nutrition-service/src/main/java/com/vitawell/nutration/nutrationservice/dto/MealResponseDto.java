package com.vitawell.nutration.nutrationservice.dto;

import com.vitawell.nutration.nutrationservice.document.MealType;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public class MealResponseDto {

    private String id;
    private String userId;
    private String name;
    private MealType mealType;
    private LocalDate date;
    private List<ConsumedFoodResponseDto> consumedFoods;
    private BigDecimal totalCalories;
    private BigDecimal totalProteins;
    private BigDecimal totalCarbohydrates;
    private BigDecimal totalFats;
    private Instant createdAt;
    private Instant updatedAt;

    public MealResponseDto() {
    }

    public MealResponseDto(String id, String userId, String name, MealType mealType, LocalDate date,
                           List<ConsumedFoodResponseDto> consumedFoods, BigDecimal totalCalories,
                           BigDecimal totalProteins, BigDecimal totalCarbohydrates, BigDecimal totalFats,
                           Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.mealType = mealType;
        this.date = date;
        this.consumedFoods = consumedFoods;
        this.totalCalories = totalCalories;
        this.totalProteins = totalProteins;
        this.totalCarbohydrates = totalCarbohydrates;
        this.totalFats = totalFats;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MealType getMealType() {
        return mealType;
    }

    public void setMealType(MealType mealType) {
        this.mealType = mealType;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public List<ConsumedFoodResponseDto> getConsumedFoods() {
        return consumedFoods;
    }

    public void setConsumedFoods(List<ConsumedFoodResponseDto> consumedFoods) {
        this.consumedFoods = consumedFoods;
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

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
