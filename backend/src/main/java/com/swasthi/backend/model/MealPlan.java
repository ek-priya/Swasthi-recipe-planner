package com.swasthi.backend.model;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "mealplans")
public class MealPlan {

    @Id
    private String id;

    private LocalDate date;

    private String mealDate;

    private Recipe recipe;

    private String reminder;

    public MealPlan() {
    }

    public MealPlan(LocalDate date, Recipe recipe, String reminder) {
        this.date = date;
        this.recipe = recipe;
        this.reminder = reminder;
    }

    public String getMealDate() {
    return mealDate;
}

public void setMealDate(String mealDate) {
    this.mealDate = mealDate;
}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Recipe getRecipe() {
        return recipe;
    }

    public void setRecipe(Recipe recipe) {
        this.recipe = recipe;
    }

    public String getReminder() {
        return reminder;
    }

    public void setReminder(String reminder) {
        this.reminder = reminder;
    }
}