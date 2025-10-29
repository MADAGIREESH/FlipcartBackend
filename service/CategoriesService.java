package com.springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.entity.Categories;
import com.springboot.entity.HomeProducts;
import com.springboot.repositories.CategoriesRepository;

import jakarta.servlet.http.HttpSession;

@Service
public class CategoriesService {
    
    @Autowired
    private CategoriesRepository categoryRepo;

    public String insertCategories(Categories categories, HttpSession session) {
        try {
            if (categories != null && categories.getName() != null) {
                // Check if merchant is logged in
                Integer merchantId = (Integer) session.getAttribute("merchantid");
                if (merchantId == null) {
                    return "Error: Merchant not logged in. Please login first.";
                }
                
                // Save category - ID will be auto-generated
                Categories save = categoryRepo.save(categories);
                
                // Store the AUTO-GENERATED category ID in session
                session.setAttribute("categoryId", save.getId());
                
                System.out.println("✅ Category inserted successfully:");
                System.out.println("   - Category ID (auto-generated): " + save.getId());
                System.out.println("   - Category Name: " + save.getName());
                System.out.println("   - Stored in session: categoryId = " + save.getId());
                
                return "Product Category '" + save.getName() + "' is inserted successfully with ID: " + save.getId();
            }
            return "Product Category is Not inserted - Category name is required";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error inserting category: " + e.getMessage();
        }
    }

    public String updateCategories(Categories categories) {
        try {
            if (categories != null) {
                categoryRepo.save(categories);
                return "Product Category is updated successfully";
            }
            return "Product Category is Not updated - null value";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error updating category: " + e.getMessage();
        }
    }

    public String deleteCategories(int id) {
        try {
            categoryRepo.deleteById(id);
            return "Product Category is deleted successfully";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error deleting category: " + e.getMessage();
        }
    }

    public List<Categories> getAllCategories() {
        return categoryRepo.findAll();
    }

    public List<Categories> getAllById(int id) {
        List<Categories> list = categoryRepo.findAllById(id);
        return list;
    }

    public String findByName(String name, HttpSession session) {
        try {
            System.out.println("🔍 Searching for category: " + name);
            
            Categories category = categoryRepo.findByName(name);
            
            if (category != null) {
                int id = category.getId();
                
                session.setAttribute("categoryId", id);
                session.setAttribute("CategoryName", category.getName());
                
                System.out.println("✅ Category found and stored in session:");
                System.out.println("   - Category ID: " + id);
                System.out.println("   - Category Name: " + category.getName());
                
                // IMPORTANT: Return message with ID so frontend can extract it
                return "Successfully Category Selected - ID: " + id;
            } else {
                System.out.println("❌ Category not found: " + name);
                return "Failed Category Selected - Category '" + name + "' not found";
            }
            
        } catch (Exception e) {
            System.err.println("❌ Error finding category: " + e.getMessage());
            e.printStackTrace();
            return "Failed Category Selected - Error: " + e.getMessage();
        }
    }
	

//	public int findByName(String keyword) {
//		
//		Categories category = categoryRepo.findByName(keyword);
//		int id = category.getId();
//		if(id != 0) {
//			return id;
//		}else {
//			
//			return 0;
//		}
//		
//	}
}



//package com.springboot.service;
//
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.springboot.entity.Categories;
//import com.springboot.repositories.CategoriesRepository;
//
//import jakarta.servlet.http.HttpSession;
//
//@Service
//public class CategoriesService {
//	
//	@Autowired
//private CategoriesRepository categoryRepo;
//
//	public String insertCategories(Categories categories, HttpSession session) {
//		if(categories!=null) {
//			Categories save = categoryRepo.save(categories);
//			
//			session.setAttribute("categoryId", save.getId());
//			
//			return "you Product Category is inserted";
//		}
//		return "you Product Category is Not inserted";
//	}
//
//	public String updateCategories(Categories categories) {
//		if(categories!=null) {
//			categoryRepo.save(categories);
//			return "you Product Category is updated";
//		}
//		return "you Product Category is Not updated";
//	}
//
//	public String deleteCategories(int id) {
//		
//			categoryRepo.deleteById(id);
//			
//		return "you Product Category is Not updated";
//	}
//
//	public List<Categories> getAllCategories() {
//		
//		return categoryRepo.findAll();
//	}
//
//	public List<Categories> getAllById(int id) {
//		
//		List<Categories> list = categoryRepo.findAllById(id);		
//		
//		return list;
//	}
//
//
//
//}
