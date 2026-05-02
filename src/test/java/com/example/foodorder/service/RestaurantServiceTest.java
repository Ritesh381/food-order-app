package com.example.foodorder.service;

import com.example.foodorder.entity.Restaurant;
import com.example.foodorder.repository.RestaurantRepository;
import com.example.foodorder.service.dto.RestaurantMenuView;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RestaurantServiceTest {

    @Mock
    private RestaurantRepository restaurantRepository;

    @InjectMocks
    private RestaurantService restaurantService;

    @Test
    void createRestaurantSavesEntity() {
        Restaurant restaurant = new Restaurant();
        restaurant.setName("Urban Eats");

        when(restaurantRepository.save(restaurant)).thenReturn(restaurant);

        Restaurant saved = restaurantService.createRestaurant(restaurant);
        Assertions.assertEquals("Urban Eats", saved.getName());
    }

    @Test
    void updateRestaurantUpdatesEntity() {
        Restaurant restaurant = new Restaurant();
        restaurant.setId(9L);
        restaurant.setName("New Name");

        when(restaurantRepository.existsById(9L)).thenReturn(true);
        when(restaurantRepository.save(restaurant)).thenReturn(restaurant);

        Restaurant updated = restaurantService.updateRestaurant(restaurant);
        Assertions.assertEquals("New Name", updated.getName());
    }

    @Test
    void fetchRestaurantMenuDetailsMapsRows() {
        List<Object[]> rows = List.of(new Object[]{"Cafe", "Soup", 6.5});
        when(restaurantRepository.fetchRestaurantMenuDetails()).thenReturn(rows);

        List<RestaurantMenuView> results = restaurantService.fetchRestaurantMenuDetails();
        Assertions.assertEquals(1, results.size());
        Assertions.assertEquals("Cafe", results.get(0).restaurantName());
        Assertions.assertEquals("Soup", results.get(0).itemName());
        Assertions.assertEquals(6.5, results.get(0).price());
    }
}
