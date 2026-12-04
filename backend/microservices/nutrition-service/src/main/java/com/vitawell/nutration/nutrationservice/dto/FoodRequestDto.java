package com.vitawell.nutration.nutrationservice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class FoodRequestDto {

    @NotBlank(message = "Food name is required")
    @Size(max = 120, message = "Food name must not exceed 120 characters")
    private String name;

    @NotBlank(message = "Category is required")
    @Size(max = 60, message = "Category must not exceed 60 characters")
    private String category;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    @NotNull(message = "Calories are required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Calories must be zero or positive")
    private BigDecimal calories;

    @NotNull(message = "Proteins are required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Proteins must be zero or positive")
    private BigDecimal proteins;

    @NotNull(message = "Carbohydrates are required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Carbohydrates must be zero or positive")
    private BigDecimal carbohydrates;

    @NotNull(message = "Fats are required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Fats must be zero or positive")
    private BigDecimal fats;

    @NotNull(message = "Serving size is required (e.g. 100 for 100g reference)")
    @DecimalMin(value = "0.01", inclusive = true, message = "Serving size must be strictly positive")
    private BigDecimal servingSize;

    @NotBlank(message = "Serving unit is required (e.g. g, ml, piece)")
    @Size(max = 30, message = "Serving unit must not exceed 30 characters")
    private String servingUnit;

    public FoodRequestDto() {
    }

    public FoodRequestDto(String name, String category, String description,
                          BigDecimal calories, BigDecimal proteins, BigDecimal carbohydrates,
                          BigDecimal fats, BigDecimal servingSize, String servingUnit) {
        this.name = name;
        this.category = category;
        this.description = description;
        this.calories = calories;
        this.proteins = proteins;
        this.carbohydrates = carbohydrates;
        this.fats = fats;
        this.servingSize = servingSize;
        this.servingUnit = servingUnit;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public BigDecimal getServingSize() {
        return servingSize;
    }

    public void setServingSize(BigDecimal servingSize) {
        this.servingSize = servingSize;
    }

    public String getServingUnit() {
        return servingUnit;
    }

    public void setServingUnit(String servingUnit) {
        this.servingUnit = servingUnit;
    }
}
