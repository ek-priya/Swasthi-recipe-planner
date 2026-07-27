package com.swasthi.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.swasthi.backend.model.Recipe;
import com.swasthi.backend.service.RecommendationService;

@RestController
@RequestMapping("/recommendations")
@CrossOrigin(origins = "*")
public class RecommendationController {

    @Autowired
    private RecommendationService recommendationService;

    @GetMapping
    public List<Recipe> getRecommendations() {
        return recommendationService.recommendRecipes();
    }

}