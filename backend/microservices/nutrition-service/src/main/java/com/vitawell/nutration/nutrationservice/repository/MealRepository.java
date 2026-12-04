package com.vitawell.nutration.nutrationservice.repository;

import com.vitawell.nutration.nutrationservice.document.Meal;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MealRepository extends MongoRepository<Meal, String> {

    List<Meal> findByUserId(String userId);

    List<Meal> findByDate(LocalDate date);

    List<Meal> findByUserIdAndDate(String userId, LocalDate date);
}
