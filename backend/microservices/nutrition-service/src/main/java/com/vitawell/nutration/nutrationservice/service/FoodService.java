package com.vitawell.nutration.nutrationservice.service;

import com.vitawell.nutration.nutrationservice.dto.FoodRequestDto;
import com.vitawell.nutration.nutrationservice.dto.FoodResponseDto;

import java.util.List;

public interface FoodService {

    FoodResponseDto createFood(FoodRequestDto requestDto);

    List<FoodResponseDto> getAllFoods();

    FoodResponseDto getFoodById(String id);

    List<FoodResponseDto> searchFoodsByName(String name);

    List<FoodResponseDto> getFoodsByCategory(String category);

    FoodResponseDto updateFood(String id, FoodRequestDto requestDto);

    void deleteFood(String id);
}
