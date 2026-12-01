package com.mfeo.cafe.controller;

import com.mfeo.cafe.entity.Category;
import com.mfeo.cafe.entity.Food;
import com.mfeo.cafe.service.CategoryService;
import com.mfeo.cafe.service.FoodService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final CategoryService categoryService;
    private final FoodService foodService;

    public HomeController(CategoryService categoryService, FoodService foodService) {
        this.categoryService = categoryService;
        this.foodService = foodService;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<Category> categories = categoryService.getAllCategoriesWithFoods();
        List<Food> popularFoods = foodService.getPopularFoods();

        long totalMenuItems = categories.stream()
                .mapToLong(c -> c.getFoods().stream().filter(Food::isAvailable).count())
                .sum();

        model.addAttribute("categories", categories);
        model.addAttribute("popularFoods", popularFoods);
        model.addAttribute("totalMenuItems", totalMenuItems);
        model.addAttribute("totalCategories", categories.size());
        return "index";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
}
