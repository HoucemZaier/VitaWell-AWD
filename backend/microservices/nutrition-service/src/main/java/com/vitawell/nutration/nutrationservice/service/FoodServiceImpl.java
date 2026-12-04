package com.vitawell.nutration.nutrationservice.service;

import com.vitawell.nutration.nutrationservice.document.Food;
import com.vitawell.nutration.nutrationservice.dto.FoodRequestDto;
import com.vitawell.nutration.nutrationservice.dto.FoodResponseDto;
import com.vitawell.nutration.nutrationservice.exception.InvalidNutritionDataException;
import com.vitawell.nutration.nutrationservice.exception.ResourceNotFoundException;
import com.vitawell.nutration.nutrationservice.repository.FoodRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class FoodServiceImpl implements FoodService {

    private final FoodRepository foodRepository;

    public FoodServiceImpl(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @Override
    public FoodResponseDto createFood(FoodRequestDto requestDto) {
        validateFoodDto(requestDto);
        Food food = new Food();
        copyToEntity(requestDto, food);
        return toResponseDto(foodRepository.save(food));
    }

    @Override
    public List<FoodResponseDto> getAllFoods() {
        return foodRepository.findAll().stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public FoodResponseDto getFoodById(String id) {
        Food food = foodRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Food", "id", id));
        return toResponseDto(food);
    }

    @Override
    public List<FoodResponseDto> searchFoodsByName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidNutritionDataException("Search query parameter 'name' cannot be empty");
        }
        return foodRepository.findByNameContainingIgnoreCase(name.trim()).stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public List<FoodResponseDto> getFoodsByCategory(String category) {
        if (category == null || category.isBlank()) {
            throw new InvalidNutritionDataException("Category parameter cannot be empty");
        }
        return foodRepository.findByCategoryIgnoreCase(category.trim()).stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public FoodResponseDto updateFood(String id, FoodRequestDto requestDto) {
        validateFoodDto(requestDto);
        Food existing = foodRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Food", "id", id));
        copyToEntity(requestDto, existing);
        return toResponseDto(foodRepository.save(existing));
    }

    @Override
    public void deleteFood(String id) {
        if (!foodRepository.existsById(id)) {
            throw new ResourceNotFoundException("Food", "id", id);
        }
        foodRepository.deleteById(id);
    }

    private void validateFoodDto(FoodRequestDto dto) {
        if (dto.getServingSize() == null || dto.getServingSize().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidNutritionDataException("Serving size must be greater than zero");
        }
        if (dto.getCalories() == null || dto.getCalories().compareTo(BigDecimal.ZERO) < 0
                || dto.getProteins() == null || dto.getProteins().compareTo(BigDecimal.ZERO) < 0
                || dto.getCarbohydrates() == null || dto.getCarbohydrates().compareTo(BigDecimal.ZERO) < 0
                || dto.getFats() == null || dto.getFats().compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidNutritionDataException("Nutritional values cannot be negative");
        }
    }

    private void copyToEntity(FoodRequestDto dto, Food entity) {
        entity.setName(dto.getName().trim());
        entity.setCategory(dto.getCategory().trim());
        entity.setDescription(dto.getDescription());
        entity.setCalories(dto.getCalories());
        entity.setProteins(dto.getProteins());
        entity.setCarbohydrates(dto.getCarbohydrates());
        entity.setFats(dto.getFats());
        entity.setServingSize(dto.getServingSize());
        entity.setServingUnit(dto.getServingUnit().trim());
    }

    private FoodResponseDto toResponseDto(Food entity) {
        return new FoodResponseDto(
                entity.getId(),
                entity.getName(),
                entity.getCategory(),
                entity.getDescription(),
                entity.getCalories(),
                entity.getProteins(),
                entity.getCarbohydrates(),
                entity.getFats(),
                entity.getServingSize(),
                entity.getServingUnit(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
