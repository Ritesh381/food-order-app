package com.example.foodorder.service;

import com.example.foodorder.entity.MenuItem;
import com.example.foodorder.entity.Restaurant;
import com.example.foodorder.repository.MenuItemRepository;
import com.example.foodorder.repository.RestaurantRepository;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MenuItemServiceTest {

    @Mock
    private MenuItemRepository menuItemRepository;

    @Mock
    private RestaurantRepository restaurantRepository;

    @InjectMocks
    private MenuItemService menuItemService;

    @Test
    void createMenuItemLinksRestaurant() {
        Restaurant restaurant = new Restaurant();
        restaurant.setId(3L);

        MenuItem menuItem = new MenuItem();
        menuItem.setItemName("Salad");

        when(restaurantRepository.findById(3L)).thenReturn(Optional.of(restaurant));
        when(menuItemRepository.save(menuItem)).thenReturn(menuItem);

        MenuItem saved = menuItemService.createMenuItem(menuItem, 3L);
        Assertions.assertEquals("Salad", saved.getItemName());
        Assertions.assertEquals(restaurant, saved.getRestaurant());
    }
}
