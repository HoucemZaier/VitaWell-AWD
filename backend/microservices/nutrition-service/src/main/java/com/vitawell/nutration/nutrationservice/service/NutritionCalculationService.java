package com.vitawell.nutration.nutrationservice.service;

import com.vitawell.nutration.nutrationservice.document.ConsumedFood;
import com.vitawell.nutration.nutrationservice.document.Food;
import com.vitawell.nutration.nutrationservice.document.Meal;
import com.vitawell.nutration.nutrationservice.exception.InvalidNutritionDataException;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.function.Function;

@Component
public class NutritionCalculationService {

    public static final int SCALE = 2;
    public static final RoundingMode ROUNDING = RoundingMode.HALF_UP;
    public static final BigDecimal DEFAULT_REF_SIZE = new BigDecimal("100.00");

    public BigDecimal scaleMacro(BigDecimal baseAmount, BigDecimal consumedAmount, BigDecimal refServingSize) {
        if (baseAmount == null || baseAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidNutritionDataException("Base nutritional value must be non-null and non-negative");
        }
        if (consumedAmount == null || consumedAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidNutritionDataException("Consumed quantity must be greater than zero");
        }
        BigDecimal effectiveRef = (refServingSize != null && refServingSize.compareTo(BigDecimal.ZERO) > 0)
                ? refServingSize
                : DEFAULT_REF_SIZE;

        return baseAmount
                .multiply(consumedAmount)
                .divide(effectiveRef, SCALE, ROUNDING);
    }

    public ConsumedFood buildConsumedFood(Food food, BigDecimal consumedQuantity) {
        if (food == null) {
            throw new InvalidNutritionDataException("Referenced food cannot be null");
        }
        BigDecimal refSize = food.getServingSize();
        return new ConsumedFood(
                food.getId(),
                food.getName(),
                consumedQuantity.setScale(SCALE, ROUNDING),
                food.getServingUnit(),
                scaleMacro(food.getCalories(), consumedQuantity, refSize),
                scaleMacro(food.getProteins(), consumedQuantity, refSize),
                scaleMacro(food.getCarbohydrates(), consumedQuantity, refSize),
                scaleMacro(food.getFats(), consumedQuantity, refSize)
        );
    }

    public BigDecimal sumFoodMacros(List<ConsumedFood> items, Function<ConsumedFood, BigDecimal> extractor) {
        if (items == null || items.isEmpty()) {
            return BigDecimal.ZERO.setScale(SCALE, ROUNDING);
        }
        BigDecimal sum = BigDecimal.ZERO;
        for (ConsumedFood item : items) {
            BigDecimal val = extractor.apply(item);
            if (val != null) {
                sum = sum.add(val);
            }
        }
        return sum.setScale(SCALE, ROUNDING);
    }

    public BigDecimal sumMealMacros(List<Meal> meals, Function<Meal, BigDecimal> extractor) {
        if (meals == null || meals.isEmpty()) {
            return BigDecimal.ZERO.setScale(SCALE, ROUNDING);
        }
        BigDecimal sum = BigDecimal.ZERO;
        for (Meal meal : meals) {
            BigDecimal val = extractor.apply(meal);
            if (val != null) {
                sum = sum.add(val);
            }
        }
        return sum.setScale(SCALE, ROUNDING);
    }

    public void applyMealTotals(Meal meal) {
        List<ConsumedFood> items = meal.getConsumedFoods();
        meal.setTotalCalories(sumFoodMacros(items, ConsumedFood::getCalories));
        meal.setTotalProteins(sumFoodMacros(items, ConsumedFood::getProteins));
        meal.setTotalCarbohydrates(sumFoodMacros(items, ConsumedFood::getCarbohydrates));
        meal.setTotalFats(sumFoodMacros(items, ConsumedFood::getFats));
    }
}
