package com.mfeo.cafe.service;

import com.mfeo.cafe.entity.Food;

import java.util.List;

public interface FoodService {

    List<Food> getAllAvailableFoods();

    List<Food> getPopularFoods();

    List<Food> getFoodsByCategorySlug(String slug);

    List<Food> searchFoods(String keyword);

    Food getFoodById(Long id);
}
