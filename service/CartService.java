package com.springboot.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.entity.Cart;
import com.springboot.entity.HomeProducts;
import com.springboot.repositories.CartRepository;
import com.springboot.repositories.HomeProductsRepository;

import jakarta.transaction.Transactional;

@Service
public class CartService {
	
	@Autowired
	private CartRepository cartRepo;
	
	@Autowired
    private HomeProductsRepository productRepository;

	public String insertCart(Cart cart) {
		Cart save = cartRepo.save(cart);
		
		return save!=null ? "your cart is inserted":"Your cart is not inserted";
	}

	public String updateCart(int id, Cart cart) {
		
		if(cartRepo.findById(id)!=null) {
			cartRepo.save(cart);
			return "Your Cart is Updated Successfully";
		}
		return "Your cart is not updated";
	}

	public String deleteCart(int id) {
		
		if(cartRepo.findById(id)!=null) {
			cartRepo.deleteById(id);
			return "your cart is deleted successfully";
		}
		return "Your details are in flipcart database";
	}

	public List<Cart> getAllCart() {
		
		
		return cartRepo.findAll();
	}

	public Object getById(int id) {
		
		Cart cart = cartRepo.findById(id);
		if(cart!=null) {
			return cart;
		}
		return new NullPointerException("cart is empty");
	}
	
	public List<Map<String, Object>> getCartByUserId(int userid) {
        List<Cart> cartItems = cartRepo.findByUserid(userid);
        List<Map<String, Object>> result = new ArrayList<>();
        
        for (Cart cart : cartItems) {
            Optional<HomeProducts> product = productRepository.findById(cart.getProductid());
            if (product.isPresent()) {
                Map<String, Object> item = new HashMap<>();
                item.put("cartid", cart.getId());
                item.put("productid", product.get().getId());
                item.put("productname", product.get().getName());
                item.put("productimage", product.get().getImage());
                item.put("productprice", product.get().getPrice());
                item.put("brand", product.get().getBrand());
                item.put("quantity", cart.getQuantity());
                result.add(item);
            }
        }
        
        return result;
    }

	 @Transactional
	    public String clearCart(int userid) {
	        try {
	            cartRepo.deleteByUserid(userid);
	            return "Cart cleared successfully";
	        } catch (Exception e) {
	            return "Error: " + e.getMessage();
	        }
	    }
}
