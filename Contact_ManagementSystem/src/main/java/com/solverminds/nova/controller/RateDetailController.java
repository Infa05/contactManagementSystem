package com.solverminds.nova.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.solverminds.nova.dto.RateDetailDto;
import com.solverminds.nova.entity.RateDetail;
import com.solverminds.nova.exception.CustomException;
import com.solverminds.nova.service.RateDetailService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/rate-detail")
public class RateDetailController {
	private static final Logger logger = LoggerFactory.getLogger(RateDetailController.class);
	
	@Autowired
	RateDetailService service;
	
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> create(@Valid @RequestBody RateDetailDto dto) throws CustomException {
        logger.info("POST RateDetail contractNo: {}", dto.getContractNo());
        RateDetail saved = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public ResponseEntity<?> getById(@PathVariable Integer id) throws CustomException {
        logger.info("GET RateDetail by id: {}", id);
        RateDetailDto dto = service.getById(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAll() {
        logger.info("GET all RateDetails");
        List<RateDetailDto> list = service.getAll();
        return ResponseEntity.ok(list);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody RateDetailDto dto) throws CustomException {
        logger.info("PUT update RateDetail id: {}", id);
        RateDetail updated = service.update(id, dto);
        return ResponseEntity.ok(updated);
    }

}
