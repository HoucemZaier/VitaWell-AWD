package com.vitawell.nutration.nutrationservice.controller;

import com.vitawell.nutration.nutrationservice.dto.DailyNutritionalSummaryDto;
import com.vitawell.nutration.nutrationservice.dto.MealRequestDto;
import com.vitawell.nutration.nutrationservice.dto.MealResponseDto;
import com.vitawell.nutration.nutrationservice.service.MealService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/nutrition/meals")
public class MealController {

    private final MealService mealService;

    public MealController(MealService mealService) {
        this.mealService = mealService;
    }

    @PostMapping
    public ResponseEntity<MealResponseDto> registerMeal(@Valid @RequestBody MealRequestDto payload) {
        return ResponseEntity.status(HttpStatus.CREATED).body(mealService.createMeal(payload));
    }

    @GetMapping
    public ResponseEntity<List<MealResponseDto>> fetchAllMeals() {
        return ResponseEntity.ok(mealService.getAllMeals());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MealResponseDto> fetchMealById(@PathVariable String id) {
        return ResponseEntity.ok(mealService.getMealById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<MealResponseDto>> fetchByUser(@PathVariable String userId) {
        return ResponseEntity.ok(mealService.getMealsByUserId(userId));
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<MealResponseDto>> fetchByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(mealService.getMealsByDate(date));
    }

    @GetMapping("/user/{userId}/date/{date}")
    public ResponseEntity<List<MealResponseDto>> fetchByUserAndDate(
            @PathVariable String userId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(mealService.getMealsByUserIdAndDate(userId, date));
    }

    @GetMapping("/user/{userId}/date/{date}/summary")
    public ResponseEntity<DailyNutritionalSummaryDto> fetchDailyTrackingSummary(
            @PathVariable String userId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(mealService.getDailyNutritionalSummary(userId, date));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MealResponseDto> modifyMeal(
            @PathVariable String id,
            @Valid @RequestBody MealRequestDto payload) {
        return ResponseEntity.ok(mealService.updateMeal(id, payload));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeMeal(@PathVariable String id) {
        mealService.deleteMeal(id);
        return ResponseEntity.noContent().build();
    }
}
