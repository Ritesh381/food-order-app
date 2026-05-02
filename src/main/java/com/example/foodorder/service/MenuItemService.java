package com.example.foodorder.service;

import com.example.foodorder.entity.MenuItem;
import com.example.foodorder.entity.Restaurant;
import com.example.foodorder.exception.ResourceNotFoundException;
import com.example.foodorder.repository.MenuItemRepository;
import com.example.foodorder.repository.RestaurantRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final RestaurantRepository restaurantRepository;

    public MenuItemService(MenuItemRepository menuItemRepository, RestaurantRepository restaurantRepository) {
        this.menuItemRepository = menuItemRepository;
        this.restaurantRepository = restaurantRepository;
    }

    public MenuItem createMenuItem(MenuItem menuItem, Long restaurantId) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
            .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id " + restaurantId));
        menuItem.setRestaurant(restaurant);
        return menuItemRepository.save(menuItem);
    }

    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    public MenuItem updateMenuItem(MenuItem menuItem, Long restaurantId) {
        if (menuItem.getId() == null || !menuItemRepository.existsById(menuItem.getId())) {
            throw new ResourceNotFoundException("Menu item not found with id " + menuItem.getId());
        }
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
            .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found with id " + restaurantId));
        menuItem.setRestaurant(restaurant);
        return menuItemRepository.save(menuItem);
    }
}
