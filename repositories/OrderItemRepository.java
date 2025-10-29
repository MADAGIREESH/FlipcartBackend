package com.springboot.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.entity.Orderitem;

public interface OrderItemRepository extends JpaRepository<Orderitem, Integer>{

	List<Orderitem> findByOrderid(int id);

}
