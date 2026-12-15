package com.example.smart_food_ordering_system.controller;

import com.example.smart_food_ordering_system.service.FoodRecommendationService;
import com.example.smart_food_ordering_system.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FoodController {

    @Autowired
    private FoodRecommendationService recommendationService;

    @Autowired
    private FoodService defaultFoodService;

    @Autowired
    @Qualifier("vegFoodService")
    private FoodService vegFoodService;

    @Autowired
    @Qualifier("nonVegFoodService")
    @Lazy
    private FoodService nonVegFoodService;

    // Default food
    @GetMapping("/food/default")
    public String getDefaultFood() {
        return defaultFoodService.getFoodDetails();
    }

    // Vegetarian food
    @GetMapping("/food/veg")
    public String getVegFood() {
        return vegFoodService.getFoodDetails();
    }

    // Non-vegetarian food
    @GetMapping("/food/nonveg")
    public String getNonVegFood() {
        return nonVegFoodService.getFoodDetails();
    }

    // Recommended food
    @GetMapping("/food/recommendation")
    public String getRecommendation() {
        return recommendationService.getRecommendation();
    }
}