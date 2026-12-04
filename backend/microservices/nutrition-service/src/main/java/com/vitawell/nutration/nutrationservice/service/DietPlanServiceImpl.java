package com.vitawell.nutration.nutrationservice.service;

import com.vitawell.nutration.nutrationservice.document.DailyMealPlan;
import com.vitawell.nutration.nutrationservice.document.DietPlan;
import com.vitawell.nutration.nutrationservice.document.DietPlanStatus;
import com.vitawell.nutration.nutrationservice.dto.DailyMealPlanDto;
import com.vitawell.nutration.nutrationservice.dto.DietPlanRequestDto;
import com.vitawell.nutration.nutrationservice.dto.DietPlanResponseDto;
import com.vitawell.nutration.nutrationservice.exception.InvalidNutritionDataException;
import com.vitawell.nutration.nutrationservice.exception.ResourceNotFoundException;
import com.vitawell.nutration.nutrationservice.repository.DietPlanRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class DietPlanServiceImpl implements DietPlanService {

    private final DietPlanRepository dietPlanRepository;

    public DietPlanServiceImpl(DietPlanRepository dietPlanRepository) {
        this.dietPlanRepository = dietPlanRepository;
    }

    @Override
    public DietPlanResponseDto createDietPlan(DietPlanRequestDto requestDto) {
        validateDates(requestDto);
        DietPlan plan = new DietPlan();
        copyToEntity(requestDto, plan);
        if (plan.getStatus() == null) {
            plan.setStatus(DietPlanStatus.ACTIVE);
        }
        return toResponseDto(dietPlanRepository.save(plan));
    }

    @Override
    public List<DietPlanResponseDto> getAllDietPlans() {
        return dietPlanRepository.findAll().stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public DietPlanResponseDto getDietPlanById(String id) {
        DietPlan plan = dietPlanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DietPlan", "id", id));
        return toResponseDto(plan);
    }

    @Override
    public List<DietPlanResponseDto> getDietPlansByUserId(String userId) {
        return dietPlanRepository.findByUserId(userId).stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public List<DietPlanResponseDto> getActiveDietPlans() {
        return dietPlanRepository.findByStatus(DietPlanStatus.ACTIVE).stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public DietPlanResponseDto updateDietPlan(String id, DietPlanRequestDto requestDto) {
        validateDates(requestDto);
        DietPlan existing = dietPlanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DietPlan", "id", id));
        copyToEntity(requestDto, existing);
        if (requestDto.getStatus() != null) {
            existing.setStatus(requestDto.getStatus());
        }
        return toResponseDto(dietPlanRepository.save(existing));
    }

    @Override
    public DietPlanResponseDto updateDietPlanStatus(String id, DietPlanStatus status) {
        if (status == null) {
            throw new InvalidNutritionDataException("Diet plan status is required");
        }
        DietPlan existing = dietPlanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DietPlan", "id", id));
        existing.setStatus(status);
        return toResponseDto(dietPlanRepository.save(existing));
    }

    @Override
    public void deleteDietPlan(String id) {
        if (!dietPlanRepository.existsById(id)) {
            throw new ResourceNotFoundException("DietPlan", "id", id);
        }
        dietPlanRepository.deleteById(id);
    }

    private void validateDates(DietPlanRequestDto dto) {
        if (dto.getStartDate() == null || dto.getEndDate() == null) {
            throw new InvalidNutritionDataException("Both startDate and endDate must be provided");
        }
        if (dto.getEndDate().isBefore(dto.getStartDate())) {
            throw new InvalidNutritionDataException("endDate cannot be earlier than startDate");
        }
    }

    private void copyToEntity(DietPlanRequestDto dto, DietPlan plan) {
        plan.setUserId(dto.getUserId().trim());
        plan.setName(dto.getName().trim());
        plan.setDescription(dto.getDescription());
        plan.setObjective(dto.getObjective());
        plan.setDailyCalorieTarget(dto.getDailyCalorieTarget());
        plan.setDailyProteinTarget(dto.getDailyProteinTarget());
        plan.setDailyCarbohydrateTarget(dto.getDailyCarbohydrateTarget());
        plan.setDailyFatTarget(dto.getDailyFatTarget());
        plan.setStartDate(dto.getStartDate());
        plan.setEndDate(dto.getEndDate());
        if (dto.getStatus() != null) {
            plan.setStatus(dto.getStatus());
        }
        if (dto.getDailyMealOrganization() != null) {
            plan.setDailyMealOrganization(dto.getDailyMealOrganization().stream()
                    .map(d -> new DailyMealPlan(d.getDayOfWeek(), d.getMealsByType(), d.getNotes()))
                    .toList());
        } else {
            plan.setDailyMealOrganization(Collections.emptyList());
        }
    }

    private DietPlanResponseDto toResponseDto(DietPlan plan) {
        List<DailyMealPlanDto> orgDtos = plan.getDailyMealOrganization() != null
                ? plan.getDailyMealOrganization().stream()
                .map(d -> new DailyMealPlanDto(d.getDayOfWeek(), d.getMealsByType(), d.getNotes()))
                .toList()
                : Collections.emptyList();

        return new DietPlanResponseDto(
                plan.getId(),
                plan.getUserId(),
                plan.getName(),
                plan.getDescription(),
                plan.getObjective(),
                plan.getDailyCalorieTarget(),
                plan.getDailyProteinTarget(),
                plan.getDailyCarbohydrateTarget(),
                plan.getDailyFatTarget(),
                plan.getStartDate(),
                plan.getEndDate(),
                orgDtos,
                plan.getStatus(),
                plan.getCreatedAt(),
                plan.getUpdatedAt()
        );
    }
}
