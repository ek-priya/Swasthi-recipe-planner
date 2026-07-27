package com.swasthi.backend.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.swasthi.backend.model.Inventory;
import com.swasthi.backend.model.Recipe;
import com.swasthi.backend.model.UserPreference;
import com.swasthi.backend.util.InventoryChecker;
import com.swasthi.backend.util.RecipeScorer;

@Service
public class RecommendationService {

    @Autowired
    private RecipeService recipeService;

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private UserPreferenceService userPreferenceService;

    @Autowired
    private InventoryChecker inventoryChecker;

    @Autowired
    private RecipeScorer recipeScorer;

    public List<Recipe> recommendRecipes() {

        List<Recipe> recipes = recipeService.getAllRecipes();
        List<Inventory> inventory = inventoryService.getAllInventory();
        UserPreference preference = userPreferenceService.getPreference();

        List<RecipeScore> recommendedRecipes = new ArrayList<>();

        for (Recipe recipe : recipes) {

            // Skip recipes that cannot be cooked
            if (!inventoryChecker.canCook(recipe, inventory)) {
                continue;
            }

            int score = recipeScorer.calculateScore(recipe, preference);

            recommendedRecipes.add(new RecipeScore(recipe, score));
        }

        recommendedRecipes.sort(
                Comparator.comparingInt(RecipeScore::getScore).reversed());

        List<Recipe> result = new ArrayList<>();

        for (RecipeScore rs : recommendedRecipes) {
            result.add(rs.getRecipe());
        }

        return result;
    }

    /**
     * Helper class for sorting recipes by score
     */
    private static class RecipeScore {

        private final Recipe recipe;
        private final int score;

        public RecipeScore(Recipe recipe, int score) {
            this.recipe = recipe;
            this.score = score;
        }

        public Recipe getRecipe() {
            return recipe;
        }

        public int getScore() {
            return score;
        }
    }
}