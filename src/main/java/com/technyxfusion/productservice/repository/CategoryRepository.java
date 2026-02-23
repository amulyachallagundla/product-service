package com.technyxfusion.productservice.repository;

import com.technyxfusion.productservice.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
    boolean existsByTitle(String title);
    Optional<Category> findByTitle(String title);
}
