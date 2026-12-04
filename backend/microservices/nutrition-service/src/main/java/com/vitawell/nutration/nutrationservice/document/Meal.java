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

@Document(collection = "meals")
public class Meal {

    @Id
    private String id;

    @Indexed
    private String userId;

    private String name;

    private MealType mealType;

    @Indexed
    private LocalDate date;

    private List<ConsumedFood> consumedFoods = new ArrayList<>();

    @Field(targetType = FieldType.DECIMAL128)
    private BigDecimal totalCalories;

    @Field(targetType = FieldType.DECIMAL128)
    private BigDecimal totalProteins;

    @Field(targetType = FieldType.DECIMAL128)
    private BigDecimal totalCarbohydrates;

    @Field(targetType = FieldType.DECIMAL128)
    private BigDecimal totalFats;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;

    public Meal() {
    }

    public Meal(String id, String userId, String name, MealType mealType, LocalDate date,
                List<ConsumedFood> consumedFoods, BigDecimal totalCalories,
                BigDecimal totalProteins, BigDecimal totalCarbohydrates, BigDecimal totalFats) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.mealType = mealType;
        this.date = date;
        this.consumedFoods = consumedFoods != null ? consumedFoods : new ArrayList<>();
        this.totalCalories = totalCalories;
        this.totalProteins = totalProteins;
        this.totalCarbohydrates = totalCarbohydrates;
        this.totalFats = totalFats;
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

    public List<ConsumedFood> getConsumedFoods() {
        return consumedFoods;
    }

    public void setConsumedFoods(List<ConsumedFood> consumedFoods) {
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
