package com.example.foodorder.controller;

import com.example.foodorder.entity.Restaurant;
import com.example.foodorder.service.RestaurantService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/restaurants")
public class RestaurantController {

    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @GetMapping
    public String listRestaurants(Model model) {
        model.addAttribute("restaurants", restaurantService.getAllRestaurants());
        return "restaurant-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("restaurant", new Restaurant());
        return "restaurant-form";
    }

    @PostMapping("/save")
    public String saveRestaurant(@Valid @ModelAttribute("restaurant") Restaurant restaurant,
                                 BindingResult bindingResult,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            return "restaurant-form";
        }
        try {
            restaurantService.createRestaurant(restaurant);
            return "redirect:/restaurants";
        } catch (DataIntegrityViolationException ex) {
            model.addAttribute("errorMessage", "Unable to save restaurant. Please verify the data.");
            return "restaurant-form";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("restaurant", restaurantService.getRestaurantById(id));
        return "restaurant-edit";
    }

    @PostMapping("/update")
    public String updateRestaurant(@Valid @ModelAttribute("restaurant") Restaurant restaurant,
                                   BindingResult bindingResult,
                                   Model model) {
        if (bindingResult.hasErrors()) {
            return "restaurant-edit";
        }
        try {
            restaurantService.updateRestaurant(restaurant);
            return "redirect:/restaurants";
        } catch (DataIntegrityViolationException ex) {
            model.addAttribute("errorMessage", "Unable to update restaurant. Please verify the data.");
            return "restaurant-edit";
        }
    }

    @GetMapping("/menu")
    public String showRestaurantMenu(Model model) {
        model.addAttribute("menuDetails", restaurantService.fetchRestaurantMenuDetails());
        return "restaurant-menu";
    }
}
