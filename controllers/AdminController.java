package com.springboot.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.springboot.entity.Merchant;
import com.springboot.entity.Users;
import com.springboot.service.MerchantService;
import com.springboot.service.UserService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/flipcart/Admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private MerchantService merchantService;
    
    
    
    
    
    

    // ---------------------- USER SECTION ----------------------

    @GetMapping("/user/login")
    public ResponseEntity<?> loginUser(@RequestParam String email, @RequestParam String password,HttpSession session) {
        Optional<Users> user = userService.loginUser(email, password, session);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.status(401).body("Invalid email or password");
        }
    }

    @GetMapping("/user")
    public List<Users> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/user")
    public String insertUser(@RequestBody Users user) {
        System.out.println("Inserting new user");
        return userService.insertUser(user);
    }

    @PutMapping("/user/{id}")
    public String updateUser(@PathVariable int id, @RequestBody Users user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/user/{id}")
    public String deleteUser(@PathVariable int id) {
        return userService.deleteUser(id);
    }

    
    
    
    
    
    // ---------------------- MERCHANT SECTION ----------------------

    @GetMapping("/merchant")
    public List<Merchant> getAllMerchant() {
        return merchantService.getAllMerchant();
    }

    @GetMapping("/merchant/{id}")
    public Merchant getMerchantById(@PathVariable int id) {
        return merchantService.getMerchantById(id);
    }

    @PostMapping("/merchant")
    public String insertMerchant(@RequestBody Merchant merchant) {
        System.out.println("Inserting new merchant");
        return merchantService.insertMerchant(merchant);
    }

    @PutMapping("/merchant/{id}")
    public String updateMerchant(@PathVariable int id, @RequestBody Merchant merchant) {
        return merchantService.updateMerchant(id, merchant);
    }

    @DeleteMapping("/merchant/{id}")
    public String deleteMerchant(@PathVariable int id) {
        return merchantService.deleteMerchant(id);
    }

    @GetMapping("/merchant/login")
    public ResponseEntity<?> loginMerchant(@RequestParam String email, @RequestParam String password, HttpSession session) {
        Optional<Merchant> merchant = merchantService.loginMerchant(email, password,session);
        if (merchant.isPresent()) {
            return ResponseEntity.ok(merchant.get());
        } else {
            return ResponseEntity.status(401).body("Invalid email or password");
        }
    }
}
