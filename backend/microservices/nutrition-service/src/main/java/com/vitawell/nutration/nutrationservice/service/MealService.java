package com.vitawell.nutration.nutrationservice.service;

import com.vitawell.nutration.nutrationservice.dto.DailyNutritionalSummaryDto;
import com.vitawell.nutration.nutrationservice.dto.MealRequestDto;
import com.vitawell.nutration.nutrationservice.dto.MealResponseDto;

import java.time.LocalDate;
import java.util.List;

public interface MealService {

    MealResponseDto createMeal(MealRequestDto requestDto);

    List<MealResponseDto> getAllMeals();

    MealResponseDto getMealById(String id);

    List<MealResponseDto> getMealsByUserId(String userId);

    List<MealResponseDto> getMealsByDate(LocalDate date);

    List<MealResponseDto> getMealsByUserIdAndDate(String userId, LocalDate date);

    DailyNutritionalSummaryDto getDailyNutritionalSummary(String userId, LocalDate date);

    MealResponseDto updateMeal(String id, MealRequestDto requestDto);

    void deleteMeal(String id);
}
