package com.vitawell.nutration.nutrationservice.dto;

import com.vitawell.nutration.nutrationservice.document.DietObjective;
import com.vitawell.nutration.nutrationservice.document.DietPlanStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class DietPlanRequestDto {

    @NotBlank(message = "User ID is required")
    private String userId;

    @NotBlank(message = "Diet plan name is required")
    @Size(max = 120, message = "Diet plan name must not exceed 120 characters")
    private String name;

    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;

    @NotNull(message = "Objective is required (WEIGHT_LOSS, WEIGHT_MAINTENANCE, MUSCLE_GAIN, HEALTHY_EATING)")
    private DietObjective objective;

    @NotNull(message = "Daily calorie target is required")
    @DecimalMin(value = "0.01", inclusive = true, message = "Daily calorie target must be strictly positive")
    private BigDecimal dailyCalorieTarget;

    @NotNull(message = "Daily protein target is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Daily protein target must be zero or positive")
    private BigDecimal dailyProteinTarget;

    @NotNull(message = "Daily carbohydrate target is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Daily carbohydrate target must be zero or positive")
    private BigDecimal dailyCarbohydrateTarget;

    @NotNull(message = "Daily fat target is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Daily fat target must be zero or positive")
    private BigDecimal dailyFatTarget;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    @Valid
    private List<DailyMealPlanDto> dailyMealOrganization;

    private DietPlanStatus status;

    public DietPlanRequestDto() {
    }

    public DietPlanRequestDto(String userId, String name, String description, DietObjective objective,
                              BigDecimal dailyCalorieTarget, BigDecimal dailyProteinTarget,
                              BigDecimal dailyCarbohydrateTarget, BigDecimal dailyFatTarget,
                              LocalDate startDate, LocalDate endDate,
                              List<DailyMealPlanDto> dailyMealOrganization, DietPlanStatus status) {
        this.userId = userId;
        this.name = name;
        this.description = description;
        this.objective = objective;
        this.dailyCalorieTarget = dailyCalorieTarget;
        this.dailyProteinTarget = dailyProteinTarget;
        this.dailyCarbohydrateTarget = dailyCarbohydrateTarget;
        this.dailyFatTarget = dailyFatTarget;
        this.startDate = startDate;
        this.endDate = endDate;
        this.dailyMealOrganization = dailyMealOrganization;
        this.status = status;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public DietObjective getObjective() {
        return objective;
    }

    public void setObjective(DietObjective objective) {
        this.objective = objective;
    }

    public BigDecimal getDailyCalorieTarget() {
        return dailyCalorieTarget;
    }

    public void setDailyCalorieTarget(BigDecimal dailyCalorieTarget) {
        this.dailyCalorieTarget = dailyCalorieTarget;
    }

    public BigDecimal getDailyProteinTarget() {
        return dailyProteinTarget;
    }

    public void setDailyProteinTarget(BigDecimal dailyProteinTarget) {
        this.dailyProteinTarget = dailyProteinTarget;
    }

    public BigDecimal getDailyCarbohydrateTarget() {
        return dailyCarbohydrateTarget;
    }

    public void setDailyCarbohydrateTarget(BigDecimal dailyCarbohydrateTarget) {
        this.dailyCarbohydrateTarget = dailyCarbohydrateTarget;
    }

    public BigDecimal getDailyFatTarget() {
        return dailyFatTarget;
    }

    public void setDailyFatTarget(BigDecimal dailyFatTarget) {
        this.dailyFatTarget = dailyFatTarget;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public List<DailyMealPlanDto> getDailyMealOrganization() {
        return dailyMealOrganization;
    }

    public void setDailyMealOrganization(List<DailyMealPlanDto> dailyMealOrganization) {
        this.dailyMealOrganization = dailyMealOrganization;
    }

    public DietPlanStatus getStatus() {
        return status;
    }

    public void setStatus(DietPlanStatus status) {
        this.status = status;
    }
}
