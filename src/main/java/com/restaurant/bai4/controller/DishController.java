package com.restaurant.bai4.controller;

import com.restaurant.bai4.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class DishController {
    private final List<Dish> dishes;

    public DishController() {
        dishes = new ArrayList<>();
        dishes.add(new Dish("1", "abc", 100, "ACTIVE"));
        dishes.add(new Dish("2", "def", 200, "ACTIVE"));
        dishes.add(new Dish("3", "ghi", 150, "ACTIVE"));
    }

    @GetMapping("/dishes")
    public String getDishes(Model model) {
        model.addAttribute("dishes", dishes);
        return "dishes";
    }

    @GetMapping("/edit/{id}")
    public String getEditForm(@PathVariable String id, Model model, RedirectAttributes redirectAttributes) {
        Dish dish = findDishById(id);
        if (dish == null) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/dishes";
        }
        model.addAttribute("dish", dish);
        return "edit-dish";
    }

    @PostMapping("/update/{id}")
    public String updateDish(@PathVariable String id, @ModelAttribute Dish dish, RedirectAttributes redirectAttributes) {
        Dish existingDish = findDishById(id);
        if (existingDish == null) {
            redirectAttributes.addFlashAttribute("error", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/dishes";
        }
        existingDish.setName(dish.getName());
        existingDish.setPrice(dish.getPrice());
        existingDish.setIsAvailable(dish.getIsAvailable());
        redirectAttributes.addFlashAttribute("success", "Cập nhật thành công!");
        return "redirect:/dishes";
    }

    private Dish findDishById(String id) {
        return dishes.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
