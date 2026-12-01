package com.mfeo.cafe.repository;

import com.mfeo.cafe.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    List<Category> findAllByOrderByDisplayOrderAscIdAsc();

    @Query("SELECT DISTINCT c FROM Category c LEFT JOIN FETCH c.foods f ORDER BY c.displayOrder ASC, c.id ASC")
    List<Category> findAllWithFoodsOrderByDisplayOrder();

    Optional<Category> findBySlug(String slug);

    Optional<Category> findByNameIgnoreCase(String name);
}
