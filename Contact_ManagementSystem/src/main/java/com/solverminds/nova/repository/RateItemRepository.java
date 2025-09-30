package com.solverminds.nova.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.solverminds.nova.entity.RateItem;

@Repository
public interface RateItemRepository  extends JpaRepository<RateItem, Integer>{

}
