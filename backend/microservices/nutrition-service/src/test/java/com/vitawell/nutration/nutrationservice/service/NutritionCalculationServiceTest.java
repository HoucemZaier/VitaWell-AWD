package com.vitawell.nutration.nutrationservice.service;

import com.vitawell.nutration.nutrationservice.document.ConsumedFood;
import com.vitawell.nutration.nutrationservice.document.Food;
import com.vitawell.nutration.nutrationservice.document.Meal;
import com.vitawell.nutration.nutrationservice.document.MealType;
import com.vitawell.nutration.nutrationservice.exception.InvalidNutritionDataException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NutritionCalculationServiceTest {

    private NutritionCalculationService calculationService;

    @BeforeEach
    void setUp() {
        calculationService = new NutritionCalculationService();
    }

    @Test
    void shouldScaleMacrosCorrectlyFor150gFrom100gReference() {
        // 200 kcal per 100g -> 150g = 300.00 kcal
        Food chicken = new Food(
                "food-1",
                "Grilled Chicken Breast",
                "Protein",
                "Lean chicken breast",
                new BigDecimal("200.00"),
                new BigDecimal("31.00"),
                new BigDecimal("0.00"),
                new BigDecimal("3.60"),
                new BigDecimal("100.00"),
                "g"
        );

        ConsumedFood consumed = calculationService.buildConsumedFood(chicken, new BigDecimal("150"));

        assertEquals(new BigDecimal("300.00"), consumed.getCalories());
        assertEquals(new BigDecimal("46.50"), consumed.getProteins());
        assertEquals(new BigDecimal("0.00"), consumed.getCarbohydrates());
        assertEquals(new BigDecimal("5.40"), consumed.getFats());
        assertEquals(new BigDecimal("150.00"), consumed.getQuantity());
    }

    @Test
    void shouldCalculateMealTotalsAcrossMultipleFoodsAndQuantities() {
        Food oats = new Food(
                "f-oats", "Rolled Oats", "Grains", "Whole grain oats",
                new BigDecimal("389.00"), new BigDecimal("16.90"),
                new BigDecimal("66.30"), new BigDecimal("6.90"),
                new BigDecimal("100.00"), "g"
        );
        Food banana = new Food(
                "f-banana", "Banana", "Fruit", "Fresh banana",
                new BigDecimal("89.00"), new BigDecimal("1.10"),
                new BigDecimal("22.80"), new BigDecimal("0.30"),
                new BigDecimal("100.00"), "g"
        );

        ConsumedFood c1 = calculationService.buildConsumedFood(oats, new BigDecimal("80"));
        ConsumedFood c2 = calculationService.buildConsumedFood(banana, new BigDecimal("120"));

        Meal meal = new Meal();
        meal.setUserId("user-101");
        meal.setName("Morning Oatmeal Bowl");
        meal.setMealType(MealType.BREAKFAST);
        meal.setDate(LocalDate.of(2026, 11, 23));
        meal.setConsumedFoods(List.of(c1, c2));

        calculationService.applyMealTotals(meal);

        // Oats 80g: cal=311.20, prot=13.52, carb=53.04, fat=5.52
        // Banana 120g: cal=106.80, prot=1.32, carb=27.36, fat=0.36
        // Total: cal=418.00, prot=14.84, carb=80.40, fat=5.88
        assertEquals(new BigDecimal("418.00"), meal.getTotalCalories());
        assertEquals(new BigDecimal("14.84"), meal.getTotalProteins());
        assertEquals(new BigDecimal("80.40"), meal.getTotalCarbohydrates());
        assertEquals(new BigDecimal("5.88"), meal.getTotalFats());
    }

    @Test
    void shouldThrowExceptionWhenConsumedQuantityIsZeroOrNegative() {
        assertThrows(InvalidNutritionDataException.class, () ->
                calculationService.scaleMacro(new BigDecimal("100"), BigDecimal.ZERO, new BigDecimal("100")));
        assertThrows(InvalidNutritionDataException.class, () ->
                calculationService.scaleMacro(new BigDecimal("100"), new BigDecimal("-25"), new BigDecimal("100")));
    }
}
