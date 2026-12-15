package com.example.smart_food_ordering_system.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class NonVegFoodService implements FoodService{
    public String getFoodDetails(){
        return "Butter Chicken || Mutton ";
    }
}
