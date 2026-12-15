package com.example.smart_food_ordering_system.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Lazy
@Primary
public class VegFoodService implements FoodService{
    public String getFoodDetails(){
        return "Chole Bhature || Pav Bhaji";
    }
}
