package com.springboot.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.springboot.entity.Merchant;

@Repository //this annotation for safety purpose only you cannot put also it doesn't cause any issue
public interface MerchantRepository extends JpaRepository<Merchant, Integer>{
	Optional<Merchant> findByEmail(String email);
    Optional<Merchant> findByEmailAndPassword(String email, String password);
    
//    @Query("SELECT m FROM Merchant m WHERE m.id = :id")
//    Merchant findMerchantById(@Param("id") int id);
    
    public Merchant findById(int id);

}
