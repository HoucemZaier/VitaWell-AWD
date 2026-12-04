package com.vitawell.nutration.nutrationservice.repository;

import com.vitawell.nutration.nutrationservice.document.DietPlan;
import com.vitawell.nutration.nutrationservice.document.DietPlanStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DietPlanRepository extends MongoRepository<DietPlan, String> {

    List<DietPlan> findByUserId(String userId);

    List<DietPlan> findByStatus(DietPlanStatus status);

    List<DietPlan> findByUserIdAndStatus(String userId, DietPlanStatus status);
}
