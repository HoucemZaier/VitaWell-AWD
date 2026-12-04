package com.vitawell.nutration.nutrationservice.dto;

import java.math.BigDecimal;

public class ConsumedFoodResponseDto {

    private String foodId;
    private String foodName;
    private BigDecimal quantity;
    private String servingUnit;
    private BigDecimal calories;
    private BigDecimal proteins;
    private BigDecimal carbohydrates;
    private BigDecimal fats;

    public ConsumedFoodResponseDto() {
    }

    public ConsumedFoodResponseDto(String foodId, String foodName, BigDecimal quantity, String servingUnit,
                                   BigDecimal calories, BigDecimal proteins, BigDecimal carbohydrates, BigDecimal fats) {
        this.foodId = foodId;
        this.foodName = foodName;
        this.quantity = quantity;
        this.servingUnit = servingUnit;
        this.calories = calories;
        this.proteins = proteins;
        this.carbohydrates = carbohydrates;
        this.fats = fats;
    }

    public String getFoodId() {
        return foodId;
    }

    public void setFoodId(String foodId) {
        this.foodId = foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public String getServingUnit() {
        return servingUnit;
    }

    public void setServingUnit(String servingUnit) {
        this.servingUnit = servingUnit;
    }

    public BigDecimal getCalories() {
        return calories;
    }

    public void setCalories(BigDecimal calories) {
        this.calories = calories;
    }

    public BigDecimal getProteins() {
        return proteins;
    }

    public void setProteins(BigDecimal proteins) {
        this.proteins = proteins;
    }

    public BigDecimal getCarbohydrates() {
        return carbohydrates;
    }

    public void setCarbohydrates(BigDecimal carbohydrates) {
        this.carbohydrates = carbohydrates;
    }

    public BigDecimal getFats() {
        return fats;
    }

    public void setFats(BigDecimal fats) {
        this.fats = fats;
    }
}
