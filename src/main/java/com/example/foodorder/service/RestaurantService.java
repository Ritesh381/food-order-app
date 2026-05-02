package com.example.foodorder.service;

import com.example.foodorder.entity.Restaurant;
import com.example.foodorder.exception.ResourceNotFoundException;
import com.example.foodorder.repository.RestaurantRepository;
import com.example.foodorder.service.dto.RestaurantMenuView;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public Restaurant createRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    public Restaurant getRestaurantById(Long id) {
        return restaurantRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id " + id));
    }

    public Restaurant updateRestaurant(Restaurant restaurant) {
        if (restaurant.getId() == null || !restaurantRepository.existsById(restaurant.getId())) {
            throw new ResourceNotFoundException("Restaurant not found with id " + restaurant.getId());
        }
        return restaurantRepository.save(restaurant);
    }

    public List<RestaurantMenuView> fetchRestaurantMenuDetails() {
        return restaurantRepository.fetchRestaurantMenuDetails().stream()
            .map(row -> new RestaurantMenuView((String) row[0], (String) row[1], (Double) row[2]))
            .toList();
    }
}
