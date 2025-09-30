package com.solverminds.nova.controller;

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

import com.solverminds.nova.dto.RateRequestHeaderDto;
import com.solverminds.nova.entity.RateRequestHeader;
import com.solverminds.nova.exception.CustomException;
import com.solverminds.nova.service.RateRequestHeaderService;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/rate-request")
public class RateRequestHeaderController {
	private static final Logger logger = LoggerFactory.getLogger(RateRequestHeaderController.class);
	@Autowired
	RateRequestHeaderService service;

	@PostMapping("/ post_request")
	@PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
	public ResponseEntity<?> create(@Valid @RequestBody RateRequestHeaderDto dto) throws CustomException {
		logger.info("POST RateRequestHeader: {}", dto.getRequestId());
		RateRequestHeader saved = service.create(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}
	
	@GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
    public ResponseEntity<?> getById(@PathVariable String id) throws CustomException {
        logger.info("GET RateRequestHeader by ID: {}", id);
        RateRequestHeaderDto dto = service.getById(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAll() {
        logger.info("GET all RateRequestHeaders");
        List<RateRequestHeaderDto> list = service.getAll();
        return ResponseEntity.ok(list);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody RateRequestHeaderDto dto) throws CustomException {
        logger.info("PUT update RateRequestHeader: {}", id);
        RateRequestHeader updated = service.update(id, dto);
        return ResponseEntity.ok(updated);
    }

}
