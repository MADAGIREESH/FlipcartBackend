package com.springboot.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.entity.HomeProducts;
import com.springboot.service.HomeProductsService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/flipcart/homeProduct")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class HomeProductsController {
    
    @Autowired
    public HomeProductsService homeProductService;
    
    @GetMapping
    public List<HomeProducts> getAllProducts() {
        return homeProductService.getAllProducts();
    }
    
    @GetMapping("/{id}")
    public Optional<HomeProducts> getProductsById(@PathVariable int id) {
        return homeProductService.getProductsById(id);
    }
    
    // FIXED: Correct endpoint for getting products by merchant ID
    @GetMapping("/findAllProducts/{merchantId}")
    public List<HomeProducts> getAllProductsByMerchantId(@PathVariable int merchantId) {
        return homeProductService.getAllProductsByMerchantId(merchantId);
    }
    
    @PostMapping
    public String insertProduct(@RequestBody HomeProducts homeProducts, HttpSession session) {
        try {
            if (session != null && homeProducts != null) {
                
                Integer merchantId = (Integer) session.getAttribute("merchantid");
                Integer categoryId = (Integer) session.getAttribute("categoryId");
                
                if (merchantId == null) {
                    return "Error: Merchant not logged in. Please login again.";
                }
                
                if (categoryId == null) {
                    return "Error: Category not selected. Please select a category first.";
                }
                
                homeProducts.setCategoryid(categoryId);
                homeProducts.setMerchantid(merchantId);
                
                String result = homeProductService.insertProduct(homeProducts, session);
                return result;
            }
            return "Product is not inserted - Invalid request";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error inserting product: " + e.getMessage();
        }
    }
    
    @PutMapping("/{id}")
    public String updateHomeProducts(@PathVariable int id, @RequestBody HomeProducts homeProducts) {
        System.out.println("🔍 UPDATE - Received request:");
        System.out.println("   - Path ID: " + id);
        System.out.println("   - Product: " + homeProducts);
        
        return homeProductService.updateHomeProducts(id, homeProducts);
    }
    
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        return homeProductService.deleteHomeProducts(id);
    }
    @GetMapping("/search/{keyword}")
    public List<HomeProducts> searchProducts(@PathVariable String keyword) {
        return homeProductService.searchProducts(keyword);
    }
}
