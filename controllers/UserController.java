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

import com.springboot.entity.Users;
import com.springboot.service.UserService;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("flipcart/users")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class UserController {

//	
//    private final FlipcartCloneApplication flipcartCloneApplication; //// this is alternate of the @CrossOrgion
	
	@Autowired
	public UserService flipCartService;

//    FlipcartController(FlipcartCloneApplication flipcartCloneApplication) {
//        this.flipcartCloneApplication = flipcartCloneApplication;
//    }

	@GetMapping
	public List<Users> getAllUsers(){
		return flipCartService.getAllUsers();
	}
	@GetMapping("{id}")
	public Users getByUsers(@PathVariable int id){
		return flipCartService.getByUsers(id);
	}
	
	@PostMapping
	public String insertUser(@RequestBody Users user) {
		System.out.println("you in insert");
		
		return flipCartService.insertUser(user);
	}
	
	@PutMapping("{id}")
	public String updateUser(@PathVariable int id,@RequestBody Users user) {
		return flipCartService.updateUser(id, user);
	}
	
	@DeleteMapping("{id}")
	public  String deleteUser(@PathVariable int id) {
		return flipCartService.deleteUser(id);
	}
	
	@GetMapping("/login")
    public ResponseEntity<?> loginUser(@RequestParam String email, @RequestParam String password,HttpSession session) {
		
        Optional<Users> user = flipCartService.loginUser(email, password,session);
        if (user.isPresent()) {
//        	Users users = user.get();
            return ResponseEntity.ok(user.get()); // Return user data if valid
            
        } else {
            return ResponseEntity.status(401).body("Invalid email or password");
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
//import org.springframework.web.bind.annotation.*;
//
//import com.springboot.entity.Users;
//import com.springboot.service.FlipcartService;
//
//@RestController
//@RequestMapping("flipcart/users/")            // Ensure leading slash and consistent base path
//@CrossOrigin(origins = "*")
//public class FlipcartController {
//
//    @Autowired
//    private FlipcartService flipCartService;
//
//    @GetMapping
//    public ResponseEntity<List<Users>> getAllUsers() {
//        List<Users> list = flipCartService.getAllUsers();
//        return ResponseEntity.ok(list);
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<Users> getUserById(@PathVariable int id) {
//        Optional<Users> userOpt = flipCartService.getUserById(id);
//        return userOpt
//            .map(ResponseEntity::ok)
//            .orElse(ResponseEntity.notFound().build());
//    }
//
//    @PostMapping
//    public ResponseEntity<String> insertUser(@RequestBody Users user) {
//        String result = flipCartService.insertUser(user);
//        if (result.toLowerCase().contains("error")) {
//            return ResponseEntity.badRequest().body(result);
//        }
//        return ResponseEntity.status(201).body(result);
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<String> updateUser(@PathVariable int id, @RequestBody Users user) {
//        String result = flipCartService.updateUser(id, user);
//        if (result.toLowerCase().contains("not found")) {
//            return ResponseEntity.notFound().build();
//        }
//        return ResponseEntity.ok(result);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<String> deleteUser(@PathVariable int id) {
//        String result = flipCartService.deleteUser(id);
//        if (result.toLowerCase().contains("not found")) {
//            return ResponseEntity.notFound().build();
//        }
//        return ResponseEntity.ok(result);
//    }
//}

























