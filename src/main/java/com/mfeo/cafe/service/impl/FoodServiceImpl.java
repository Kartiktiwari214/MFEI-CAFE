package com.mfeo.cafe.service.impl;

import com.mfeo.cafe.entity.Food;
import com.mfeo.cafe.exception.ResourceNotFoundException;
import com.mfeo.cafe.repository.FoodRepository;
import com.mfeo.cafe.service.FoodService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FoodServiceImpl implements FoodService {

    private final FoodRepository foodRepository;

    public FoodServiceImpl(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Food> getAllAvailableFoods() {
        return foodRepository.findAllAvailableWithCategory();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Food> getPopularFoods() {
        return foodRepository.findPopularFoodsWithCategory();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Food> getFoodsByCategorySlug(String slug) {
        return foodRepository.findByCategorySlugWithCategory(slug);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Food> searchFoods(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return getAllAvailableFoods();
        }
        return foodRepository.searchAvailableFoods(keyword.trim());
    }

    @Override
    @Transactional(readOnly = true)
    public Food getFoodById(Long id) {
        return foodRepository.findByIdWithCategory(id)
                .orElseThrow(() -> new ResourceNotFoundException("Food item not found with ID: " + id));
    }
}
