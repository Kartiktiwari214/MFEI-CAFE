package com.mfeo.cafe.repository;

import com.mfeo.cafe.entity.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface FoodRepository extends JpaRepository<Food, Long> {

    @Query("SELECT f FROM Food f JOIN FETCH f.category c WHERE f.available = true ORDER BY c.displayOrder ASC, f.displayOrder ASC, f.id ASC")
    List<Food> findAllAvailableWithCategory();

    @Query("SELECT f FROM Food f JOIN FETCH f.category c WHERE f.available = true AND f.popular = true ORDER BY c.displayOrder ASC, f.displayOrder ASC, f.id ASC")
    List<Food> findPopularFoodsWithCategory();

    @Query("SELECT f FROM Food f JOIN FETCH f.category c WHERE c.slug = :slug AND f.available = true ORDER BY f.displayOrder ASC, f.id ASC")
    List<Food> findByCategorySlugWithCategory(@Param("slug") String slug);

    @Query("SELECT f FROM Food f JOIN FETCH f.category c WHERE f.available = true AND (LOWER(f.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%'))) ORDER BY c.displayOrder ASC, f.displayOrder ASC, f.id ASC")
    List<Food> searchAvailableFoods(@Param("keyword") String keyword);

    @Query("SELECT f FROM Food f JOIN FETCH f.category c WHERE f.id = :id")
    Optional<Food> findByIdWithCategory(@Param("id") Long id);

    @Query("SELECT f FROM Food f JOIN FETCH f.category c WHERE f.id IN :ids")
    List<Food> findAllByIdInWithCategory(@Param("ids") java.util.Collection<Long> ids);

    Optional<Food> findByCategoryIdAndNameIgnoreCase(Long categoryId, String name);
}
