package com.swasthi.backend.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.swasthi.backend.model.MealPlan;
import com.swasthi.backend.repository.MealPlanRepository;

@Service
public class ReminderService {

    @Autowired
    private MealPlanRepository mealPlanRepository;

    public List<String> getTodayReminders() {

        List<MealPlan> mealPlans = mealPlanRepository.findAll();
        List<String> reminders = new ArrayList<>();

        for (MealPlan meal : mealPlans) {

            if (meal.getReminder() != null &&
                !meal.getReminder().isBlank()) {

                reminders.add(
                        meal.getMealDate()
                        + " : "
                        + meal.getRecipe().getName()
                        + " -> "
                        + meal.getReminder());
            }
        }

        return reminders;
    }
}