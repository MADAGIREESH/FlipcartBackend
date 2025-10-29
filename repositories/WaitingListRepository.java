package com.springboot.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.entity.WaitingList;

@Repository
public interface WaitingListRepository extends JpaRepository<WaitingList, Integer>{

}
