package com.example.foodorder.repository;

import com.example.foodorder.entity.MenuItem;
import com.example.foodorder.entity.Restaurant;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

@DataJpaTest
@ActiveProfiles("test")
class MenuItemRepositoryTest {

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Test
    void saveAndFetchMenuItems() {
        Restaurant restaurant = new Restaurant();
        restaurant.setName("Cafe Bliss");
        restaurant.setLocation("Uptown");
        restaurant.setRating(4.0);
        restaurantRepository.save(restaurant);

        MenuItem menuItem = new MenuItem();
        menuItem.setItemName("Mocha");
        menuItem.setCategory("Beverage");
        menuItem.setPrice(5.75);
        menuItem.setRestaurant(restaurant);
        menuItemRepository.save(menuItem);

        List<MenuItem> items = menuItemRepository.findAll();
        Assertions.assertEquals(1, items.size());
        Assertions.assertEquals("Mocha", items.get(0).getItemName());
    }
}
