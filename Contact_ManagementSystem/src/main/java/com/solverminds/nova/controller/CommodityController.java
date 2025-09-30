package com.solverminds.nova.controller;

import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.solverminds.nova.dto.CommodityDto;
import com.solverminds.nova.entity.Commodity;
import com.solverminds.nova.exception.CustomException;
import com.solverminds.nova.service.CommodityService;

import java.util.List;

@RestController
@RequestMapping("/api/commodity")
public class CommodityController {
	 private static final Logger logger = LoggerFactory.getLogger(CommodityController.class);
	 @Autowired
	 CommodityService service;
	 
	 @PostMapping("/create")
	    @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<?> create(@Valid @RequestBody CommodityDto dto) throws CustomException {
	        logger.info("POST Commodity with contractNo: {}", dto.getContractNo());
	        Commodity saved = service.create(dto);
	        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	    }

	    @GetMapping("/{id}")
	    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
	    public ResponseEntity<?> getById(@PathVariable Integer id) throws CustomException {
	        logger.info("GET Commodity by id: {}", id);
	        CommodityDto dto = service.getById(id);
	        return ResponseEntity.ok(dto);
	    }

	    @GetMapping("/all")
	    @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<?> getAll() {
	        logger.info("GET all Commodities");
	        List<CommodityDto> list = service.getAll();
	        return ResponseEntity.ok(list);
	    }
	    
	    @PutMapping("/{id}")
	    @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody CommodityDto dto) throws CustomException {
	        logger.info("PUT update Commodity id: {}", id);
	        Commodity updated = service.update(id, dto);
	        return ResponseEntity.ok(updated);
	    }

}
