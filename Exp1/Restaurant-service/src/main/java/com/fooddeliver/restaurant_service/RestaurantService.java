package com.fooddeliver.restaurant_service;


import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class RestaurantService {

    public List<Restaurant> getAllRestaurants() {
        return Arrays.asList(
            new Restaurant(1, "Paradise", "Vijayawada"),
            new Restaurant(2, "Dominos", "Guntur"),
            new Restaurant(3, "KFC", "Hyderabad")
        );
    }
}