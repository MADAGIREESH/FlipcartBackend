package com.springboot.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.entity.Categories;

@Repository
public interface CategoriesRepository extends JpaRepository<Categories, Integer>{

	List<Categories> findAllById(int id);
	 Categories findByName(String name);

}
