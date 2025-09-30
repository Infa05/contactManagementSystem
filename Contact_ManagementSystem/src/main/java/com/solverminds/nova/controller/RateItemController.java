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

import com.solverminds.nova.dto.RateItemDto;
import com.solverminds.nova.entity.RateItem;
import com.solverminds.nova.exception.CustomException;
import com.solverminds.nova.service.RateItemService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/rate-item")
public class RateItemController {
	  private static final Logger logger = LoggerFactory.getLogger(RateItemController.class);
	  @Autowired
	  RateItemService service;
	  
	  
	  @PostMapping
	    @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<?> create(@Valid @RequestBody RateItemDto dto) throws CustomException {
	        logger.info("POST RateItem contractNo: {}", dto.getContractNo());
	        RateItem saved = service.create(dto);
	        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	    }

	    @GetMapping("/{id}")
	    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
	    public ResponseEntity<?> getById(@PathVariable Integer id) throws CustomException {
	        logger.info("GET RateItem by id: {}", id);
	        RateItemDto dto = service.getById(id);
	        return ResponseEntity.ok(dto);
	    }

	    @GetMapping
	    @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<?> getAll() {
	        logger.info("GET all RateItems");
	        List<RateItemDto> list = service.getAll();
	        return ResponseEntity.ok(list);
	    }

	    @PutMapping("/{id}")
	    @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody RateItemDto dto) throws CustomException {
	        logger.info("PUT update RateItem id: {}", id);
	        RateItem updated = service.update(id, dto);
	        return ResponseEntity.ok(updated);
	    }
	    

}
