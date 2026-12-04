package com.vitawell.nutration.nutrationservice.service;

import com.vitawell.nutration.nutrationservice.document.DietObjective;
import com.vitawell.nutration.nutrationservice.document.DietPlan;
import com.vitawell.nutration.nutrationservice.document.DietPlanStatus;
import com.vitawell.nutration.nutrationservice.document.Food;
import com.vitawell.nutration.nutrationservice.document.Meal;
import com.vitawell.nutration.nutrationservice.document.MealType;
import com.vitawell.nutration.nutrationservice.dto.ConsumedFoodRequestDto;
import com.vitawell.nutration.nutrationservice.dto.DailyNutritionalSummaryDto;
import com.vitawell.nutration.nutrationservice.dto.DietPlanRequestDto;
import com.vitawell.nutration.nutrationservice.dto.DietPlanResponseDto;
import com.vitawell.nutration.nutrationservice.dto.MealRequestDto;
import com.vitawell.nutration.nutrationservice.dto.MealResponseDto;
import com.vitawell.nutration.nutrationservice.exception.InvalidNutritionDataException;
import com.vitawell.nutration.nutrationservice.exception.ResourceNotFoundException;
import com.vitawell.nutration.nutrationservice.repository.DietPlanRepository;
import com.vitawell.nutration.nutrationservice.repository.FoodRepository;
import com.vitawell.nutration.nutrationservice.repository.MealRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MealAndDietPlanServiceTest {

    @Mock
    private MealRepository mealRepository;

    @Mock
    private FoodRepository foodRepository;

    @Mock
    private DietPlanRepository dietPlanRepository;

    private MealServiceImpl mealService;
    private DietPlanServiceImpl dietPlanService;

    @BeforeEach
    void setUp() {
        NutritionCalculationService calculationService = new NutritionCalculationService();
        mealService = new MealServiceImpl(mealRepository, foodRepository, calculationService);
        dietPlanService = new DietPlanServiceImpl(dietPlanRepository);
    }

    @Test
    void shouldCreateMealAndRecalculateNutritionalTotalsOnUpdate() {
        Food salmon = new Food(
                "food-salmon", "Atlantic Salmon", "Fish", "Fresh salmon fillet",
                new BigDecimal("208.00"), new BigDecimal("20.40"),
                new BigDecimal("0.00"), new BigDecimal("13.40"),
                new BigDecimal("100.00"), "g"
        );

        when(foodRepository.findById("food-salmon")).thenReturn(Optional.of(salmon));
        when(mealRepository.save(any(Meal.class))).thenAnswer(inv -> {
            Meal m = inv.getArgument(0);
            if (m.getId() == null) {
                m.setId("meal-1");
            }
            return m;
        });

        MealRequestDto createReq = new MealRequestDto(
                "user-1", "Salmon Lunch", MealType.LUNCH, LocalDate.of(2026, 11, 23),
                List.of(new ConsumedFoodRequestDto("food-salmon", new BigDecimal("200")))
        );

        MealResponseDto created = mealService.createMeal(createReq);
        assertEquals("meal-1", created.getId());
        assertEquals(new BigDecimal("416.00"), created.getTotalCalories());
        assertEquals(new BigDecimal("40.80"), created.getTotalProteins());
        assertEquals(new BigDecimal("26.80"), created.getTotalFats());

        // Now update the meal quantity to 150g and verify recalculation
        Meal storedMeal = new Meal();
        storedMeal.setId("meal-1");
        when(mealRepository.findById("meal-1")).thenReturn(Optional.of(storedMeal));

        MealRequestDto updateReq = new MealRequestDto(
                "user-1", "Salmon Lunch Adjusted", MealType.LUNCH, LocalDate.of(2026, 11, 23),
                List.of(new ConsumedFoodRequestDto("food-salmon", new BigDecimal("150")))
        );

        MealResponseDto updated = mealService.updateMeal("meal-1", updateReq);
        assertEquals(new BigDecimal("312.00"), updated.getTotalCalories());
        assertEquals(new BigDecimal("30.60"), updated.getTotalProteins());
        assertEquals(new BigDecimal("20.10"), updated.getTotalFats());
    }

    @Test
    void shouldAggregateDailyNutritionalSummaryForUserAndDate() {
        Meal m1 = new Meal("m1", "user-1", "Breakfast", MealType.BREAKFAST, LocalDate.of(2026, 11, 23),
                List.of(), new BigDecimal("450.00"), new BigDecimal("25.00"),
                new BigDecimal("55.00"), new BigDecimal("12.00"));
        Meal m2 = new Meal("m2", "user-1", "Dinner", MealType.DINNER, LocalDate.of(2026, 11, 23),
                List.of(), new BigDecimal("650.00"), new BigDecimal("45.00"),
                new BigDecimal("60.00"), new BigDecimal("22.00"));

        when(mealRepository.findByUserIdAndDate("user-1", LocalDate.of(2026, 11, 23)))
                .thenReturn(List.of(m1, m2));

        DailyNutritionalSummaryDto summary = mealService.getDailyNutritionalSummary("user-1", LocalDate.of(2026, 11, 23));

        assertEquals(2, summary.getMealCount());
        assertEquals(new BigDecimal("1100.00"), summary.getTotalCalories());
        assertEquals(new BigDecimal("70.00"), summary.getTotalProteins());
        assertEquals(new BigDecimal("115.00"), summary.getTotalCarbohydrates());
        assertEquals(new BigDecimal("34.00"), summary.getTotalFats());
    }

    @Test
    void shouldValidateDietPlanDatesAndChangeStatus() {
        DietPlanRequestDto invalidDatesReq = new DietPlanRequestDto(
                "user-1", "Invalid Plan", "End before start", DietObjective.HEALTHY_EATING,
                new BigDecimal("2000"), new BigDecimal("150"), new BigDecimal("200"), new BigDecimal("65"),
                LocalDate.of(2026, 12, 10), LocalDate.of(2026, 12, 1),
                List.of(), DietPlanStatus.ACTIVE
        );

        assertThrows(InvalidNutritionDataException.class, () -> dietPlanService.createDietPlan(invalidDatesReq));

        DietPlan existing = new DietPlan();
        existing.setId("plan-1");
        existing.setUserId("user-1");
        existing.setStatus(DietPlanStatus.ACTIVE);

        when(dietPlanRepository.findById("plan-1")).thenReturn(Optional.of(existing));
        when(dietPlanRepository.save(any(DietPlan.class))).thenAnswer(inv -> inv.getArgument(0));

        DietPlanResponseDto statusUpdated = dietPlanService.updateDietPlanStatus("plan-1", DietPlanStatus.COMPLETED);
        assertEquals(DietPlanStatus.COMPLETED, statusUpdated.getStatus());
    }

    @Test
    void shouldThrowResourceNotFoundWhenFoodMissingInMeal() {
        when(foodRepository.findById("unknown-food")).thenReturn(Optional.empty());
        MealRequestDto req = new MealRequestDto(
                "user-1", "Snack", MealType.SNACK, LocalDate.of(2026, 11, 23),
                List.of(new ConsumedFoodRequestDto("unknown-food", new BigDecimal("100")))
        );
        assertThrows(ResourceNotFoundException.class, () -> mealService.createMeal(req));
    }
}
