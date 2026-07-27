package com.swasthi.backend.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.swasthi.backend.model.Recipe;
import com.swasthi.backend.service.RecipeService;

@RestController
@RequestMapping("/recipes")
@CrossOrigin(origins = "*")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    // Add Recipe
    @PostMapping
    public Recipe addRecipe(@RequestBody Recipe recipe) {
        return recipeService.addRecipe(recipe);
    }

    // Get All Recipes
    @GetMapping
    public List<Recipe> getAllRecipes() {
        return recipeService.getAllRecipes();
    }

    // Get Recipe by ID
    @GetMapping("/{id}")
    public Optional<Recipe> getRecipeById(@PathVariable String id) {
        return recipeService.getRecipeById(id);
    }

    // Get Recipes by Meal Type
    @GetMapping("/meal/{mealType}")
    public List<Recipe> getRecipesByMealType(@PathVariable String mealType) {
        return recipeService.getRecipesByMealType(mealType);
    }

    // Weight Loss Recipes
    @GetMapping("/weight-loss")
    public List<Recipe> getWeightLossRecipes() {
        return recipeService.getWeightLossRecipes();
    }

    // Update Recipe
    @PutMapping("/{id}")
    public Recipe updateRecipe(@PathVariable String id,
                               @RequestBody Recipe recipe) {
        return recipeService.updateRecipe(id, recipe);
    }

    // Delete Recipe
    @DeleteMapping("/{id}")
    public String deleteRecipe(@PathVariable String id) {
        recipeService.deleteRecipe(id);
        return "Recipe deleted successfully.";
    }

}