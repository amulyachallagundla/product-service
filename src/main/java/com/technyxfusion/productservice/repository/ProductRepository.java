package com.technyxfusion.productservice.repository;

import com.technyxfusion.productservice.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    List<Product> findByCategory_Id(UUID categoryId);

    List<Product> findByAvailableTrueAndStockQuantityGreaterThan(int minStock);
}
