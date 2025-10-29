package com.springboot.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.entity.Merchant;
import com.springboot.entity.Users;

public interface UserRepository extends JpaRepository<Users, Integer>{
	 Optional<Users> findByEmail(String email);
	    Optional<Users> findByEmailAndPassword(String email, String password);
	    
		Merchant save(Merchant merchant);
	    
	    public Users findById(int id);

}
