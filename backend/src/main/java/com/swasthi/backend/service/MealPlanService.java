package com.swasthi.backend.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.swasthi.backend.model.Inventory;
import com.swasthi.backend.model.MealPlan;
import com.swasthi.backend.model.Recipe;
import com.swasthi.backend.repository.MealPlanRepository;
import com.swasthi.backend.util.InventoryChecker;
import com.swasthi.backend.util.ReminderUtil;

@Service
public class MealPlanService {

    @Autowired
    private MealPlanRepository mealPlanRepository;

    @Autowired
    private RecipeService recipeService;

    @Autowired
    private InventoryService inventoryService;

    @Autowired
    private InventoryChecker inventoryChecker;

    @Autowired
    private InventoryConsumptionService inventoryConsumptionService;

    @Autowired
    private ReminderUtil reminderUtil;

    public MealPlan generateMealPlan() {

        List<Recipe> recipes = recipeService.getAllRecipes();
        List<Inventory> inventory = inventoryService.getAllInventory();

        List<Recipe> eligibleRecipes = new ArrayList<>();

        for (Recipe recipe : recipes) {

            if (inventoryChecker.canCook(recipe, inventory)) {
                eligibleRecipes.add(recipe);
            }
        }

        if (eligibleRecipes.isEmpty()) {
            throw new RuntimeException(
                    "No recipes can be prepared with current inventory.");
        }

        Random random = new Random();

        Recipe selectedRecipe =
                eligibleRecipes.get(random.nextInt(eligibleRecipes.size()));

        MealPlan mealPlan = new MealPlan();

        mealPlan.setMealDate(LocalDate.now().toString());
        mealPlan.setRecipe(selectedRecipe);
        mealPlan.setReminder(
                reminderUtil.generateReminder(selectedRecipe));

        // Reduce inventory
        inventoryConsumptionService.consumeIngredients(selectedRecipe);

        return mealPlanRepository.save(mealPlan);
    }

    public MealPlan saveMealPlan(MealPlan mealPlan) {
        return mealPlanRepository.save(mealPlan);
    }

    public List<MealPlan> getAllMealPlans() {
        return mealPlanRepository.findAll();
    }

    public MealPlan getMealPlanById(String id) {
        return mealPlanRepository.findById(id).orElse(null);
    }

    public void deleteMealPlan(String id) {
        mealPlanRepository.deleteById(id);
    }
}