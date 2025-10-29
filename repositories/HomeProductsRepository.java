package com.springboot.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.entity.HomeProducts;

@Repository
public interface HomeProductsRepository extends JpaRepository<HomeProducts, Integer> {
    
    // CORRECT: Find products by merchant ID
    List<HomeProducts> findByMerchantid(int merchantId);
    
    // Find products by category ID
    List<HomeProducts> findByCategoryid(int categoryId);
    
    // Find products by merchant ID and category ID
    List<HomeProducts> findByMerchantidAndCategoryid(int merchantId, int categoryId);

	List<HomeProducts> findByNameContainingIgnoreCase(String keyword);
}
