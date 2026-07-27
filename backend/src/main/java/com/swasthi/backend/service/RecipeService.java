package com.swasthi.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.swasthi.backend.model.Recipe;
import com.swasthi.backend.repository.RecipeRepository;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    // Add Recipe
    public Recipe addRecipe(Recipe recipe) {
        return recipeRepository.save(recipe);
    }

    // Get All Recipes
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    // Get Recipe by ID
    public Optional<Recipe> getRecipeById(String id) {
        return recipeRepository.findById(id);
    }

    // Get Recipes by Meal Type
    public List<Recipe> getRecipesByMealType(String mealType) {
        return recipeRepository.findByMealType(mealType);
    }

    // Get Weight Loss Recipes
    public List<Recipe> getWeightLossRecipes() {
        return recipeRepository.findByWeightLossFriendly(true);
    }

    // Update Recipe
    public Recipe updateRecipe(String id, Recipe recipe) {
        recipe.setId(id);
        return recipeRepository.save(recipe);
    }

    // Delete Recipe
    public void deleteRecipe(String id) {
        recipeRepository.deleteById(id);
    }

}