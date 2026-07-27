package com.swasthi.backend.util;

import java.util.List;

import org.springframework.stereotype.Component;

import com.swasthi.backend.model.Inventory;
import com.swasthi.backend.model.Recipe;
import com.swasthi.backend.model.RecipeIngredient;

@Component
public class InventoryChecker {

    public boolean canCook(Recipe recipe, List<Inventory> inventoryList) {

        if (recipe == null || recipe.getIngredients() == null)
            return false;

        for (RecipeIngredient ingredient : recipe.getIngredients()) {

            boolean found = false;

            for (Inventory inventory : inventoryList) {

                if (inventory.getIngredientName()
                        .equalsIgnoreCase(ingredient.getIngredientName())) {

                    if (inventory.getQuantity() >= ingredient.getQuantity()) {
                        found = true;
                        break;
                    }
                }
            }

            if (!found)
                return false;
        }

        return true;
    }
}