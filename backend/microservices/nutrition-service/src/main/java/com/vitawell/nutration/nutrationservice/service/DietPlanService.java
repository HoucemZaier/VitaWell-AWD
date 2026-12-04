package com.vitawell.nutration.nutrationservice.service;

import com.vitawell.nutration.nutrationservice.document.DietPlanStatus;
import com.vitawell.nutration.nutrationservice.dto.DietPlanRequestDto;
import com.vitawell.nutration.nutrationservice.dto.DietPlanResponseDto;

import java.util.List;

public interface DietPlanService {

    DietPlanResponseDto createDietPlan(DietPlanRequestDto requestDto);

    List<DietPlanResponseDto> getAllDietPlans();

    DietPlanResponseDto getDietPlanById(String id);

    List<DietPlanResponseDto> getDietPlansByUserId(String userId);

    List<DietPlanResponseDto> getActiveDietPlans();

    DietPlanResponseDto updateDietPlan(String id, DietPlanRequestDto requestDto);

    DietPlanResponseDto updateDietPlanStatus(String id, DietPlanStatus status);

    void deleteDietPlan(String id);
}
