package com.vitawell.nutration.nutrationservice.controller;

import com.vitawell.nutration.nutrationservice.dto.FoodRequestDto;
import com.vitawell.nutration.nutrationservice.dto.FoodResponseDto;
import com.vitawell.nutration.nutrationservice.service.FoodService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/nutrition/foods")
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @PostMapping
    public ResponseEntity<FoodResponseDto> create(@Valid @RequestBody FoodRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(foodService.createFood(dto));
    }

    @GetMapping
    public ResponseEntity<List<FoodResponseDto>> listAll() {
        return ResponseEntity.ok(foodService.getAllFoods());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoodResponseDto> findById(@PathVariable String id) {
        return ResponseEntity.ok(foodService.getFoodById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<FoodResponseDto>> searchByName(@RequestParam("name") String name) {
        return ResponseEntity.ok(foodService.searchFoodsByName(name));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<FoodResponseDto>> listByCategory(@PathVariable String category) {
        return ResponseEntity.ok(foodService.getFoodsByCategory(category));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FoodResponseDto> modify(
            @PathVariable String id,
            @Valid @RequestBody FoodRequestDto dto) {
        return ResponseEntity.ok(foodService.updateFood(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remove(@PathVariable String id) {
        foodService.deleteFood(id);
        return ResponseEntity.noContent().build();
    }
}
