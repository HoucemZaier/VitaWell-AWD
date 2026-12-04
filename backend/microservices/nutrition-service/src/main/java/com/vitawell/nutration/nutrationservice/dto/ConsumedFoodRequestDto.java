package com.vitawell.nutration.nutrationservice.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class ConsumedFoodRequestDto {

    @NotBlank(message = "Food ID is required")
    private String foodId;

    @NotNull(message = "Consumed quantity is required")
    @DecimalMin(value = "0.01", inclusive = true, message = "Consumed quantity must be strictly positive")
    private BigDecimal quantity;

    public ConsumedFoodRequestDto() {
    }

    public ConsumedFoodRequestDto(String foodId, BigDecimal quantity) {
        this.foodId = foodId;
        this.quantity = quantity;
    }

    public String getFoodId() {
        return foodId;
    }

    public void setFoodId(String foodId) {
        this.foodId = foodId;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }
}
