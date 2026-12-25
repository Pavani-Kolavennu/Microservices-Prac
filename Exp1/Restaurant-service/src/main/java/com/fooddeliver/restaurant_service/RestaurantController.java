package com.fooddeliver.restaurant_service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class RestaurantController {

	@Autowired
    private RestaurantService service;

    

    @GetMapping("/restaurants")
    public List<Restaurant> getRestaurants() {
        return service.getAllRestaurants();
    }
}