package com.vitawell.nutration.nutrationservice.repository;

import com.vitawell.nutration.nutrationservice.document.Food;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoodRepository extends MongoRepository<Food, String> {

    List<Food> findByNameContainingIgnoreCase(String name);

    List<Food> findByCategoryIgnoreCase(String category);
}
