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

import com.springboot.entity.Categories;
import com.springboot.entity.HomeProducts;
import com.springboot.service.CategoriesService;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("flipcart/categories")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class CategoriesController {
	
	@Autowired
	private CategoriesService service;
	
	@PostMapping
	public String insertCategories(@RequestBody Categories categories, HttpSession session){
		
		return service.insertCategories(categories,session);
		
	}
	
	@PutMapping
	public String updateCategories(@RequestBody Categories categories) {
		
		return service.updateCategories(categories);
	}
	
	@DeleteMapping("{id}")
	public String deleteCategories(@PathVariable int id) {
		return service.deleteCategories(id);
	}
	
	@GetMapping
	public List<Categories> getAllCategories(){
		return service.getAllCategories();
	}
	@GetMapping("{id}")
	public List<Categories> getAllById(@PathVariable int id){
		return service.getAllById(id);
	}
	@RequestMapping("/categoriesGetAllByid")
	@GetMapping("{id}")
	public String getMethodName(@RequestParam String param) {
		return new String();
	}
	
	@GetMapping("/getByName")
	public String findByName(@RequestParam String name, HttpSession session) {
		return service.findByName(name, session);
	}

}
