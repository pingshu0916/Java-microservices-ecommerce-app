package com.pshu.app.product.domain.repository;

import com.pshu.app.product.domain.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    boolean existsBySku(String sku);
}
