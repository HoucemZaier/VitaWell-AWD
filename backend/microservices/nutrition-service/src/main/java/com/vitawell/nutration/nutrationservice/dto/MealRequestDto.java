package com.vitawell.nutration.nutrationservice.dto;

import com.vitawell.nutration.nutrationservice.document.MealType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

public class MealRequestDto {

    @NotBlank(message = "User ID is required")
    private String userId;

    @NotBlank(message = "Meal name is required")
    @Size(max = 120, message = "Meal name must not exceed 120 characters")
    private String name;

    @NotNull(message = "Meal type is required (BREAKFAST, LUNCH, DINNER, SNACK)")
    private MealType mealType;

    @NotNull(message = "Meal date is required")
    private LocalDate date;

    @NotEmpty(message = "A meal must contain at least one consumed food")
    @Valid
    private List<ConsumedFoodRequestDto> consumedFoods;

    public MealRequestDto() {
    }

    public MealRequestDto(String userId, String name, MealType mealType,
                          LocalDate date, List<ConsumedFoodRequestDto> consumedFoods) {
        this.userId = userId;
        this.name = name;
        this.mealType = mealType;
        this.date = date;
        this.consumedFoods = consumedFoods;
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

    public List<ConsumedFoodRequestDto> getConsumedFoods() {
        return consumedFoods;
    }

    public void setConsumedFoods(List<ConsumedFoodRequestDto> consumedFoods) {
        this.consumedFoods = consumedFoods;
    }
}
