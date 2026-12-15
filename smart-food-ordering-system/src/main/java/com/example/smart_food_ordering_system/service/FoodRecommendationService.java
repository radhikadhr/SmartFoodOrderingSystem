package com.example.smart_food_ordering_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
public class FoodRecommendationService {

    // @Primary selects VegFoodService by default
    @Autowired
    private FoodService foodService;

    // Specifically selects NonVegFoodService
    @Autowired
    @Qualifier("nonVegFoodService")
    @Lazy
    private FoodService recommendedFoodService;

    public String getDefaultFood() {
        return foodService.getFoodDetails();
    }

    public String getRecommendation() {
        return recommendedFoodService.getFoodDetails();
    }
}