package com.solverminds.nova.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.solverminds.nova.entity.RateDetail;
@Repository
public interface RateDetailRepository  extends JpaRepository<RateDetail, Integer> {

}
