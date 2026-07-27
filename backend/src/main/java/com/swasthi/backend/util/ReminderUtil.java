package com.swasthi.backend.util;

import org.springframework.stereotype.Component;

import com.swasthi.backend.model.Recipe;

@Component
public class ReminderUtil {

    public String generateReminder(Recipe recipe) {

        if (recipe.isRequiresSprouting()) {
            return "Start sprouting ingredients 2 days before.";
        }

        if (recipe.isRequiresSoaking()) {
            return "Soak the required ingredients tonight.";
        }

        return "No preparation required.";
    }
}