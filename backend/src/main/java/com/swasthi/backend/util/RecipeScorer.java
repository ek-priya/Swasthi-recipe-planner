package com.swasthi.backend.util;

import org.springframework.stereotype.Component;

import com.swasthi.backend.model.Recipe;
import com.swasthi.backend.model.UserPreference;

@Component
public class RecipeScorer {

    public int calculateScore(Recipe recipe, UserPreference preference) {

        int score = 0;

        // Weight loss preference
        if ("weight_loss".equalsIgnoreCase(preference.getGoal())) {

            if (recipe.isWeightLossFriendly()) {
                score += 40;
            }

            if (recipe.getCalories() <= preference.getDailyCalories() / 3) {
                score += 30;
            }
        }

        // General healthy bonus
        if (recipe.getCalories() < 300) {
            score += 20;
        }

        // Breakfast recipes
        if ("Breakfast".equalsIgnoreCase(recipe.getMealType())) {
            score += 10;
        }

        return score;
    }
}