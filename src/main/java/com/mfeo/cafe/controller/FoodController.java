package com.mfeo.cafe.controller;

import com.mfeo.cafe.entity.Category;
import com.mfeo.cafe.entity.Food;
import com.mfeo.cafe.service.CategoryService;
import com.mfeo.cafe.service.FoodService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class FoodController {

    private final CategoryService categoryService;
    private final FoodService foodService;

    public FoodController(CategoryService categoryService, FoodService foodService) {
        this.categoryService = categoryService;
        this.foodService = foodService;
    }

    @GetMapping("/menu")
    public String fullMenu(@RequestParam(name = "category", required = false) String categorySlug,
                           @RequestParam(name = "q", required = false) String query,
                           Model model) {
        List<Category> allCategories = categoryService.getAllCategoriesWithFoods();
        model.addAttribute("allCategories", allCategories);
        model.addAttribute("selectedCategorySlug", categorySlug == null ? "" : categorySlug);
        model.addAttribute("searchQuery", query == null ? "" : query.trim());

        if (query != null && !query.isBlank()) {
            List<Food> searchResults = foodService.searchFoods(query);
            model.addAttribute("filteredFoods", searchResults);
            model.addAttribute("isFilteredView", true);
            model.addAttribute("filterHeading", "Search Results for \"" + query.trim() + "\"");
        } else if (categorySlug != null && !categorySlug.isBlank()) {
            Category selected = categoryService.getCategoryBySlug(categorySlug);
            List<Food> categoryFoods = foodService.getFoodsByCategorySlug(categorySlug);
            model.addAttribute("selectedCategory", selected);
            model.addAttribute("filteredFoods", categoryFoods);
            model.addAttribute("isFilteredView", true);
            model.addAttribute("filterHeading", selected.getName());
        } else {
            model.addAttribute("categories", allCategories);
            model.addAttribute("isFilteredView", false);
        }

        return "menu";
    }
}
