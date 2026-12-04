package com.vitawell.nutration.nutrationservice.document;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "diet_plans")
public class DietPlan {

    @Id
    private String id;

    @Indexed
    private String userId;

    private String name;

    private String description;

    private DietObjective objective;

    @Field(targetType = FieldType.DECIMAL128)
    private BigDecimal dailyCalorieTarget;

    @Field(targetType = FieldType.DECIMAL128)
    private BigDecimal dailyProteinTarget;

    @Field(targetType = FieldType.DECIMAL128)
    private BigDecimal dailyCarbohydrateTarget;

    @Field(targetType = FieldType.DECIMAL128)
    private BigDecimal dailyFatTarget;

    private LocalDate startDate;

    private LocalDate endDate;

    private List<DailyMealPlan> dailyMealOrganization = new ArrayList<>();

    @Indexed
    private DietPlanStatus status;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;

    public DietPlan() {
    }

    public DietPlan(String id, String userId, String name, String description,
                    DietObjective objective, BigDecimal dailyCalorieTarget,
                    BigDecimal dailyProteinTarget, BigDecimal dailyCarbohydrateTarget,
                    BigDecimal dailyFatTarget, LocalDate startDate, LocalDate endDate,
                    List<DailyMealPlan> dailyMealOrganization, DietPlanStatus status) {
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
        this.dailyMealOrganization = dailyMealOrganization != null ? dailyMealOrganization : new ArrayList<>();
        this.status = status;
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

    public List<DailyMealPlan> getDailyMealOrganization() {
        return dailyMealOrganization;
    }

    public void setDailyMealOrganization(List<DailyMealPlan> dailyMealOrganization) {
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
