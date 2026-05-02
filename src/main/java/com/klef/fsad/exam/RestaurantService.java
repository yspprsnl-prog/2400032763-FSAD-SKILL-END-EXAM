package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepository repo;

    public Restaurant addRestaurant(Restaurant r) {
        return repo.save(r);
    }

    public List<Restaurant> getAllRestaurants() {
        return repo.findAll();
    }
}