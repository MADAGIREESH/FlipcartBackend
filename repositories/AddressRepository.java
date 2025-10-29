package com.springboot.repositories;

import com.springboot.entity.Addresses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Addresses, Integer> {
    List<Addresses> findByUserid(int userid);
}
