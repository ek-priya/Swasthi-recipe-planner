package com.swasthi.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.swasthi.backend.model.Inventory;
import com.swasthi.backend.model.Recipe;
import com.swasthi.backend.model.RecipeIngredient;
import com.swasthi.backend.repository.InventoryRepository;

@Service
public class InventoryConsumptionService {

    @Autowired
    private InventoryRepository inventoryRepository;

    public void consumeIngredients(Recipe recipe) {

        List<Inventory> inventory = inventoryRepository.findAll();

        for (RecipeIngredient ingredient : recipe.getIngredients()) {

            for (Inventory item : inventory) {

                if (item.getIngredientName().equalsIgnoreCase(
                        ingredient.getIngredientName())) {

                    item.setQuantity(
                            item.getQuantity() - (int) ingredient.getQuantity());

                    if (item.getQuantity() < 0) {
                        item.setQuantity(0);
                    }

                    inventoryRepository.save(item);
                }
            }
        }
    }
}