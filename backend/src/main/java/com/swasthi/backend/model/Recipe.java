package com.swasthi.backend.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "recipes")
public class Recipe {

    @Id
    private String id;

    private String name;
    private List<RecipeIngredient> ingredients;
    private int calories;
    private String mealType;
    private boolean requiresSprouting;
    private boolean requiresSoaking;
    private int prepHoursBefore;
    private boolean weightLossFriendly;

    public Recipe() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<RecipeIngredient> getIngredients() {
    return ingredients;
}

    public void setIngredients(List<RecipeIngredient> ingredients) {
    this.ingredients = ingredients;
}

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public String getMealType() {
        return mealType;
    }

    public void setMealType(String mealType) {
        this.mealType = mealType;
    }

    public boolean isRequiresSprouting() {
        return requiresSprouting;
    }

    public void setRequiresSprouting(boolean requiresSprouting) {
        this.requiresSprouting = requiresSprouting;
    }

    public boolean isRequiresSoaking() {
        return requiresSoaking;
    }

    public void setRequiresSoaking(boolean requiresSoaking) {
        this.requiresSoaking = requiresSoaking;
    }

    public int getPrepHoursBefore() {
        return prepHoursBefore;
    }

    public void setPrepHoursBefore(int prepHoursBefore) {
        this.prepHoursBefore = prepHoursBefore;
    }

    public boolean isWeightLossFriendly() {
        return weightLossFriendly;
    }

    public void setWeightLossFriendly(boolean weightLossFriendly) {
        this.weightLossFriendly = weightLossFriendly;
    }
}