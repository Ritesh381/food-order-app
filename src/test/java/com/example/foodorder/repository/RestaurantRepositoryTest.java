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
class RestaurantRepositoryTest {

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Test
    void saveAndFetchRestaurantMenuDetails() {
        Restaurant restaurant = new Restaurant();
        restaurant.setName("Test Kitchen");
        restaurant.setLocation("Downtown");
        restaurant.setRating(4.4);

        MenuItem menuItem = new MenuItem();
        menuItem.setItemName("Pasta");
        menuItem.setCategory("Main");
        menuItem.setPrice(11.5);
        menuItem.setRestaurant(restaurant);
        restaurant.getMenuItems().add(menuItem);

        restaurantRepository.save(restaurant);

        List<Object[]> results = restaurantRepository.fetchRestaurantMenuDetails();
        Assertions.assertFalse(results.isEmpty());
        Object[] row = results.get(0);
        Assertions.assertEquals("Test Kitchen", row[0]);
        Assertions.assertEquals("Pasta", row[1]);
        Assertions.assertEquals(11.5, (Double) row[2]);
    }
}
