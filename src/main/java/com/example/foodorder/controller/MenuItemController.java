package com.example.foodorder.controller;

import com.example.foodorder.entity.MenuItem;
import com.example.foodorder.service.MenuItemService;
import com.example.foodorder.service.RestaurantService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/menu-items")
public class MenuItemController {

    private final MenuItemService menuItemService;
    private final RestaurantService restaurantService;

    public MenuItemController(MenuItemService menuItemService, RestaurantService restaurantService) {
        this.menuItemService = menuItemService;
        this.restaurantService = restaurantService;
    }

    @GetMapping
    public String listMenuItems(Model model) {
        model.addAttribute("menuItems", menuItemService.getAllMenuItems());
        return "menu-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("menuItem", new MenuItem());
        model.addAttribute("restaurants", restaurantService.getAllRestaurants());
        return "menu-form";
    }

    @PostMapping("/save")
    public String saveMenuItem(@Valid @ModelAttribute("menuItem") MenuItem menuItem,
                               BindingResult bindingResult,
                               @RequestParam("restaurantId") Long restaurantId,
                               Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("restaurants", restaurantService.getAllRestaurants());
            return "menu-form";
        }
        try {
            menuItemService.createMenuItem(menuItem, restaurantId);
            return "redirect:/menu-items";
        } catch (DataIntegrityViolationException ex) {
            model.addAttribute("restaurants", restaurantService.getAllRestaurants());
            model.addAttribute("errorMessage", "Unable to save menu item. Please verify the data.");
            return "menu-form";
        }
    }
}
