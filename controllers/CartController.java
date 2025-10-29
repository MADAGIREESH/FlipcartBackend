package com.springboot.controllers;

import java.util.List;
import java.util.Map;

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

import com.springboot.entity.Cart;
import com.springboot.service.CartService;

@RestController
@RequestMapping("flipcart/cart/")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class CartController {
	@Autowired
	private CartService cartService;
	
	@PostMapping
	public String insertCart(@RequestBody Cart cart) {
		
		return cartService.insertCart(cart);
		
	}
	
	@PutMapping("{id}")
	public String updateCart(@PathVariable int id,@RequestBody Cart cart) {
		return cartService.updateCart(id,cart);
	}
	
	@DeleteMapping("{id}")
	public String deleteCart(@PathVariable int id) {
		return cartService.deleteCart(id);
	}
	
	@GetMapping
	public List<Cart> getAllCart(){
		return cartService.getAllCart();
	}
	@GetMapping("{id}")
	public Object getById(@PathVariable int id) {
		return cartService.getById(id);
				
	}
	@GetMapping("/user/{userid}")
    public List<Map<String, Object>> getCartByUserId(@PathVariable int userid) {
        return cartService.getCartByUserId(userid);
    }
	@DeleteMapping("/clear/{userid}")
    public String clearCart(@PathVariable int userid) {
        return cartService.clearCart(userid);
    }

}
