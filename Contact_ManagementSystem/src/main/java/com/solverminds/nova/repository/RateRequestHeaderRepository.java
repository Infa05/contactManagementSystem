package com.solverminds.nova.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.solverminds.nova.entity.RateRequestHeader;

;
@Repository
public interface RateRequestHeaderRepository extends JpaRepository<RateRequestHeader, String>{

}
