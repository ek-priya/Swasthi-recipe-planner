package com.swasthi.backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.swasthi.backend.model.MealPlan;

public interface MealPlanRepository extends MongoRepository<MealPlan, String> {

}