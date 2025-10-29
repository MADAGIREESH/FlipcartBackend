package com.springboot.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.entity.WhishList;

public interface WhishListRepository extends JpaRepository<WhishList, Integer>{

}
