package com.vitawell.nutration.nutrationservice.dto;

import com.vitawell.nutration.nutrationservice.document.DietPlanStatus;
import jakarta.validation.constraints.NotNull;

public class DietPlanStatusUpdateDto {

    @NotNull(message = "Status is required (ACTIVE, COMPLETED, CANCELLED)")
    private DietPlanStatus status;

    public DietPlanStatusUpdateDto() {
    }

    public DietPlanStatusUpdateDto(DietPlanStatus status) {
        this.status = status;
    }

    public DietPlanStatus getStatus() {
        return status;
    }

    public void setStatus(DietPlanStatus status) {
        this.status = status;
    }
}
