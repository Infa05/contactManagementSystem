package com.solverminds.nova.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.solverminds.nova.entity.RateCharge;

@Repository
public interface RateChargeRepository  extends JpaRepository<RateCharge, Integer>{

}
