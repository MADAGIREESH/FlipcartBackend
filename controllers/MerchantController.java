package com.springboot.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.entity.Merchant;
import com.springboot.service.MerchantService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/flipcart/merchant")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class MerchantController {
    
    @Autowired
    private MerchantService merchantService;
    
    @GetMapping
    public List<Merchant> getAllMerchants() {
        return merchantService.getAllMerchant();
    }
    
    @GetMapping("/{id}")
    public Merchant getMerchantById(@PathVariable int id) {
        return merchantService.getMerchantById(id);
    }
    
    @PostMapping
    public String insertMerchant(@RequestBody Merchant merchant) {
        return merchantService.insertMerchant(merchant);
    }
    
    @PutMapping("/{id}")
    public String updateMerchant(@PathVariable int id, @RequestBody Merchant merchant) {
        return merchantService.updateMerchant(id, merchant);
    }
    
    @DeleteMapping("/{id}")
    public String deleteMerchant(@PathVariable int id) {
        return merchantService.deleteMerchant(id);
    }
    
    @GetMapping("/login")
    public ResponseEntity<?> loginMerchant(
            @RequestParam String email, 
            @RequestParam String password,
            HttpSession session) {
        
        Optional<Merchant> merchantOpt = merchantService.loginMerchant(email, password, session);
        
        if (merchantOpt.isPresent()) {
            return ResponseEntity.ok(merchantOpt.get());
        } else {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }
}
















//package com.springboot.controllers;
//
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.springboot.entity.Merchant;
//import com.springboot.service.MerchantService;
//
//import jakarta.servlet.http.HttpSession;
//
//@RestController
//@RequestMapping("/flipcart/merchant")
//@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
//public class MerchantController {
//	@Autowired
//	private  MerchantService merchantService;
//	
//	@GetMapping
//	public List<Merchant> getAllMerchant(){
//		
//		return merchantService.getAllMerchant();
//	}
//	
//	@GetMapping("{id}")
//	public Merchant getMerchantById(@PathVariable int id) {
//		return merchantService.getMerchantById(id);
//	}
//	
//	
//	
//	@PostMapping
//	public String insertMerchant(@RequestBody Merchant merchant) {
//		
//		System.out.println("you in insert");
//				
//		return merchantService.insertMerchant(merchant);
//		
//	}
//	@PutMapping("{id}")
//	public String updateMerchant(@PathVariable int id, @RequestBody Merchant merchant) {
//		return merchantService.updateMerchant(id, merchant);
//	}
//	
//	@DeleteMapping("{id}")
//	public  String deleteMerchant(@PathVariable int id) {
//		return merchantService.deleteMerchant(id);
//	}
//	
//	@GetMapping("/login")
//	public ResponseEntity<?> loginMerchant(@RequestParam String email, @RequestParam String password,HttpSession session) {
//		Optional<Merchant> merchant = merchantService.loginMerchant(email, password,session);
//		if (merchant.isPresent()) {
//			System.out.println(merchant.get());
//			return ResponseEntity.ok(merchant.get()); // Return user data if valid
//		} else {
//			return ResponseEntity.status(401).body("Invalid email or password");
//		}
//	}
//
//}
