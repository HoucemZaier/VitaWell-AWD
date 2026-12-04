package com.vitawell.nutration.nutrationservice.dto;

import com.vitawell.nutration.nutrationservice.document.DietObjective;
import com.vitawell.nutration.nutrationservice.document.DietPlanStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public class DietPlanResponseDto {

    private String id;
    private String userId;
    private String name;
    private String description;
    private DietObjective objective;
    private BigDecimal dailyCalorieTarget;
    private BigDecimal dailyProteinTarget;
    private BigDecimal dailyCarbohydrateTarget;
    private BigDecimal dailyFatTarget;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<DailyMealPlanDto> dailyMealOrganization;
    private DietPlanStatus status;
    private Instant createdAt;
    private Instant updatedAt;

    public DietPlanResponseDto() {
    }

    public DietPlanResponseDto(String id, String userId, String name, String description,
                               DietObjective objective, BigDecimal dailyCalorieTarget,
                               BigDecimal dailyProteinTarget, BigDecimal dailyCarbohydrateTarget,
                               BigDecimal dailyFatTarget, LocalDate startDate, LocalDate endDate,
                               List<DailyMealPlanDto> dailyMealOrganization, DietPlanStatus status,
                               Instant createdAt, Instant updatedAt) {
        this.id = id;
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
