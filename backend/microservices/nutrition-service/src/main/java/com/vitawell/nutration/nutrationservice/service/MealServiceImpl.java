package com.vitawell.nutration.nutrationservice.service;

import com.vitawell.nutration.nutrationservice.document.ConsumedFood;
import com.vitawell.nutration.nutrationservice.document.Food;
import com.vitawell.nutration.nutrationservice.document.Meal;
import com.vitawell.nutration.nutrationservice.dto.ConsumedFoodRequestDto;
import com.vitawell.nutration.nutrationservice.dto.ConsumedFoodResponseDto;
import com.vitawell.nutration.nutrationservice.dto.DailyNutritionalSummaryDto;
import com.vitawell.nutration.nutrationservice.dto.MealRequestDto;
import com.vitawell.nutration.nutrationservice.dto.MealResponseDto;
import com.vitawell.nutration.nutrationservice.exception.InvalidNutritionDataException;
import com.vitawell.nutration.nutrationservice.exception.ResourceNotFoundException;
import com.vitawell.nutration.nutrationservice.repository.FoodRepository;
import com.vitawell.nutration.nutrationservice.repository.MealRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class MealServiceImpl implements MealService {

    private final MealRepository mealRepository;
    private final FoodRepository foodRepository;
    private final NutritionCalculationService calculationService;

    public MealServiceImpl(MealRepository mealRepository,
                           FoodRepository foodRepository,
                           NutritionCalculationService calculationService) {
        this.mealRepository = mealRepository;
        this.foodRepository = foodRepository;
        this.calculationService = calculationService;
    }

    @Override
    public MealResponseDto createMeal(MealRequestDto requestDto) {
        Meal meal = new Meal();
        populateAndCalculate(requestDto, meal);
        return toResponseDto(mealRepository.save(meal));
    }

    @Override
    public List<MealResponseDto> getAllMeals() {
        return mealRepository.findAll().stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public MealResponseDto getMealById(String id) {
        Meal meal = mealRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Meal", "id", id));
        return toResponseDto(meal);
    }

    @Override
    public List<MealResponseDto> getMealsByUserId(String userId) {
        return mealRepository.findByUserId(userId).stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public List<MealResponseDto> getMealsByDate(LocalDate date) {
        return mealRepository.findByDate(date).stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public List<MealResponseDto> getMealsByUserIdAndDate(String userId, LocalDate date) {
        return mealRepository.findByUserIdAndDate(userId, date).stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public DailyNutritionalSummaryDto getDailyNutritionalSummary(String userId, LocalDate date) {
        List<Meal> meals = mealRepository.findByUserIdAndDate(userId, date);
        List<MealResponseDto> mealDtos = meals.stream().map(this::toResponseDto).toList();
        return new DailyNutritionalSummaryDto(
                userId,
                date,
                meals.size(),
                calculationService.sumMealMacros(meals, Meal::getTotalCalories),
                calculationService.sumMealMacros(meals, Meal::getTotalProteins),
                calculationService.sumMealMacros(meals, Meal::getTotalCarbohydrates),
                calculationService.sumMealMacros(meals, Meal::getTotalFats),
                mealDtos
        );
    }

    @Override
    public MealResponseDto updateMeal(String id, MealRequestDto requestDto) {
        Meal existing = mealRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Meal", "id", id));
        populateAndCalculate(requestDto, existing);
        return toResponseDto(mealRepository.save(existing));
    }

    @Override
    public void deleteMeal(String id) {
        if (!mealRepository.existsById(id)) {
            throw new ResourceNotFoundException("Meal", "id", id);
        }
        mealRepository.deleteById(id);
    }

    private void populateAndCalculate(MealRequestDto dto, Meal meal) {
        if (dto.getConsumedFoods() == null || dto.getConsumedFoods().isEmpty()) {
            throw new InvalidNutritionDataException("A meal must include at least one consumed food item");
        }
        meal.setUserId(dto.getUserId().trim());
        meal.setName(dto.getName().trim());
        meal.setMealType(dto.getMealType());
        meal.setDate(dto.getDate());

        List<ConsumedFood> items = new ArrayList<>();
        for (ConsumedFoodRequestDto itemReq : dto.getConsumedFoods()) {
            Food food = foodRepository.findById(itemReq.getFoodId())
                    .orElseThrow(() -> new ResourceNotFoundException("Food", "id", itemReq.getFoodId()));
            items.add(calculationService.buildConsumedFood(food, itemReq.getQuantity()));
        }
        meal.setConsumedFoods(items);
        calculationService.applyMealTotals(meal);
    }

    private MealResponseDto toResponseDto(Meal meal) {
        List<ConsumedFoodResponseDto> foodDtos = meal.getConsumedFoods().stream()
                .map(cf -> new ConsumedFoodResponseDto(
                        cf.getFoodId(),
                        cf.getFoodName(),
                        cf.getQuantity(),
                        cf.getServingUnit(),
                        cf.getCalories(),
                        cf.getProteins(),
                        cf.getCarbohydrates(),
                        cf.getFats()
                ))
                .toList();
        return new MealResponseDto(
                meal.getId(),
                meal.getUserId(),
                meal.getName(),
                meal.getMealType(),
                meal.getDate(),
                foodDtos,
                meal.getTotalCalories(),
                meal.getTotalProteins(),
                meal.getTotalCarbohydrates(),
                meal.getTotalFats(),
                meal.getCreatedAt(),
                meal.getUpdatedAt()
        );
    }
}
