package com.swasthi.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.swasthi.backend.model.MealPlan;
import com.swasthi.backend.service.MealPlanService;

@RestController
@RequestMapping("/mealplan")
@CrossOrigin(origins = "*")
public class MealPlanController {

    @Autowired
    private MealPlanService mealPlanService;

    // Generate today's meal plan
    @PostMapping("/generate")
    public MealPlan generateMealPlan() {
        return mealPlanService.generateMealPlan();
    }

    // Get all saved meal plans
    @GetMapping
    public List<MealPlan> getAllMealPlans() {
        return mealPlanService.getAllMealPlans();
    }

    // Get one meal plan by ID
    @GetMapping("/{id}")
public MealPlan getMealPlan(@PathVariable String id) {
    return mealPlanService.getMealPlanById(id);
}

    // Delete meal plan
    @DeleteMapping("/{id}")
    public String deleteMealPlan(@PathVariable String id) {
        mealPlanService.deleteMealPlan(id);
        return "Meal Plan Deleted Successfully";
    }
}