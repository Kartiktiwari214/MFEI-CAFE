package com.mfeo.cafe.service.impl;

import com.mfeo.cafe.entity.Category;
import com.mfeo.cafe.exception.ResourceNotFoundException;
import com.mfeo.cafe.repository.CategoryRepository;
import com.mfeo.cafe.service.CategoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category> getAllCategories() {
        return categoryRepository.findAllByOrderByDisplayOrderAscIdAsc();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category> getAllCategoriesWithFoods() {
        return categoryRepository.findAllWithFoodsOrderByDisplayOrder();
    }

    @Override
    @Transactional(readOnly = true)
    public Category getCategoryBySlug(String slug) {
        return categoryRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + slug));
    }
}
