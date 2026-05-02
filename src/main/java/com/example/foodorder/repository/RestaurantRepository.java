package com.example.foodorder.repository;

import com.example.foodorder.entity.Restaurant;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    @Query("SELECT r.name, m.itemName, m.price FROM Restaurant r JOIN r.menuItems m")
    List<Object[]> fetchRestaurantMenuDetails();
}
