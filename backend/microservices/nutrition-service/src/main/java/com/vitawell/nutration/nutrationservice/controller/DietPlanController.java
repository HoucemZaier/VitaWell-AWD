package com.vitawell.nutration.nutrationservice.controller;

import com.vitawell.nutration.nutrationservice.dto.DietPlanRequestDto;
import com.vitawell.nutration.nutrationservice.dto.DietPlanResponseDto;
import com.vitawell.nutration.nutrationservice.dto.DietPlanStatusUpdateDto;
import com.vitawell.nutration.nutrationservice.service.DietPlanService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nutrition/diet-plans")
public class DietPlanController {

    private final DietPlanService dietPlanService;

    public DietPlanController(DietPlanService dietPlanService) {
        this.dietPlanService = dietPlanService;
    }

    @PostMapping
    public ResponseEntity<DietPlanResponseDto> registerPlan(@Valid @RequestBody DietPlanRequestDto payload) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dietPlanService.createDietPlan(payload));
    }

    @GetMapping
    public ResponseEntity<List<DietPlanResponseDto>> fetchAllPlans() {
        return ResponseEntity.ok(dietPlanService.getAllDietPlans());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DietPlanResponseDto> fetchPlanById(@PathVariable String id) {
        return ResponseEntity.ok(dietPlanService.getDietPlanById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<DietPlanResponseDto>> fetchPlansByUser(@PathVariable String userId) {
        return ResponseEntity.ok(dietPlanService.getDietPlansByUserId(userId));
    }

    @GetMapping("/active")
    public ResponseEntity<List<DietPlanResponseDto>> fetchActivePlans() {
        return ResponseEntity.ok(dietPlanService.getActiveDietPlans());
    }

    @PutMapping("/{id}")
    public ResponseEntity<DietPlanResponseDto> modifyPlan(
            @PathVariable String id,
            @Valid @RequestBody DietPlanRequestDto payload) {
        return ResponseEntity.ok(dietPlanService.updateDietPlan(id, payload));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<DietPlanResponseDto> changeStatus(
            @PathVariable String id,
            @Valid @RequestBody DietPlanStatusUpdateDto payload) {
        return ResponseEntity.ok(dietPlanService.updateDietPlanStatus(id, payload.getStatus()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removePlan(@PathVariable String id) {
        dietPlanService.deleteDietPlan(id);
        return ResponseEntity.noContent().build();
    }
}
