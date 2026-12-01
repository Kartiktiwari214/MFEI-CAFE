package com.mfeo.cafe.service;

import com.mfeo.cafe.entity.Category;

import java.util.List;

public interface CategoryService {

    List<Category> getAllCategories();

    List<Category> getAllCategoriesWithFoods();

    Category getCategoryBySlug(String slug);
}
