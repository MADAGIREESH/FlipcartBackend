package com.springboot.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.entity.Cart;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer>{

	public Cart findById(int id);
	List<Cart> findByUserid(int userid);
    Optional<Cart> findByUseridAndProductid(int userid, int productid);
    void deleteByUserid(int userid);

}
