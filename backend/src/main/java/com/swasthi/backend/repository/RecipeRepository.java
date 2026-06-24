package com.swasthi.backend.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.swasthi.backend.model.Recipe;

@Repository
public interface RecipeRepository extends MongoRepository<Recipe, String> {

    List<Recipe> findByMealType(String mealType);

    List<Recipe> findByWeightLossFriendly(boolean weightLossFriendly);
}
