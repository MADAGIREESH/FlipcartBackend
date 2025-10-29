package com.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.entity.HomeProducts;
import com.springboot.repositories.HomeProductsRepository;

import jakarta.servlet.http.HttpSession;

@Service
public class HomeProductsService {
    
    @Autowired
    private HomeProductsRepository homeRepository;
    
    public List<HomeProducts> getAllProducts() {
        return homeRepository.findAll();
    }
    
    public Optional<HomeProducts> getProductsById(int id) {
        return homeRepository.findById(id);
    }
    
    public String insertProduct(HomeProducts homeProducts, HttpSession session) {
        try {
            if (homeProducts != null) {
            	
                HomeProducts save = homeRepository.save(homeProducts);
                session.setAttribute("homeProductid", save.getId());
                
                System.out.println("✅ Product inserted successfully:");
                System.out.println("   - Product ID: " + save.getId());
                System.out.println("   - Product Name: " + save.getName());
                System.out.println("   - Merchant ID: " + save.getMerchantid());
                System.out.println("   - Category ID: " + save.getCategoryid());
                
                return "Product '" + save.getName() + "' saved successfully!";
            }
            return "Product not saved - null value";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error saving product: " + e.getMessage();
        }
    }
    
    public String updateHomeProducts(int id, HomeProducts homeProducts) {
        try {
            System.out.println("🔍 SERVICE UPDATE - Received:");
            System.out.println("   - ID: " + id);
            System.out.println("   - Product ID: " + homeProducts.getId());
            
            Optional<HomeProducts> existing = homeRepository.findById(id);
            
            if (existing.isPresent()) {
                HomeProducts productToUpdate = existing.get();
                
                // Update only provided fields
                productToUpdate.setName(homeProducts.getName());
                productToUpdate.setDescription(homeProducts.getDescription());
                productToUpdate.setPrice(homeProducts.getPrice());
                productToUpdate.setStock(homeProducts.getStock());
                productToUpdate.setBrand(homeProducts.getBrand());
                productToUpdate.setImage(homeProducts.getImage());
                productToUpdate.setCategoryid(homeProducts.getCategoryid());
                productToUpdate.setMerchantid(homeProducts.getMerchantid());
                
                homeRepository.save(productToUpdate);
                
                System.out.println("✅ Product updated successfully");
                return "Product updated successfully";
            } else {
                System.out.println("❌ Product not found with ID: " + id);
                return "Product not found with ID: " + id;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error updating product: " + e.getMessage();
        }
    }

    
    public String deleteHomeProducts(int id) {
        try {
            if (homeRepository.findById(id).isPresent()) {
                homeRepository.deleteById(id);
                return "Product deleted successfully";
            }
            return "Product not found for deletion";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error deleting product: " + e.getMessage();
        }
    }
    
    // FIXED: Changed method name to match controller
    public List<HomeProducts> getAllProductsByMerchantId(int merchantId) {
        try {
            List<HomeProducts> products = homeRepository.findByMerchantid(merchantId);
            System.out.println("📦 Fetched " + products.size() + " products for merchant ID: " + merchantId);
            return products;
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
        
       
    }
    
    public List<HomeProducts> searchProducts(String keyword) {
        return homeRepository.findByNameContainingIgnoreCase(keyword);
    }
}
