package com.swasthi.backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "preferences")
public class UserPreference {

    @Id
    private String id;

    private String goal;

    private String dietType;

    private int dailyCalories;

    private boolean likesSpicy;

    private boolean likesSweet;

    public UserPreference() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGoal() {
        return goal;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }

    public String getDietType() {
        return dietType;
    }

    public void setDietType(String dietType) {
        this.dietType = dietType;
    }

    public int getDailyCalories() {
        return dailyCalories;
    }

    public void setDailyCalories(int dailyCalories) {
        this.dailyCalories = dailyCalories;
    }

    public boolean isLikesSpicy() {
        return likesSpicy;
    }

    public void setLikesSpicy(boolean likesSpicy) {
        this.likesSpicy = likesSpicy;
    }

    public boolean isLikesSweet() {
        return likesSweet;
    }

    public void setLikesSweet(boolean likesSweet) {
        this.likesSweet = likesSweet;
    }
}