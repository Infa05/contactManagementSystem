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

import com.solverminds.nova.dto.CustomerContractDto;
import com.solverminds.nova.entity.CustomerContract;
import com.solverminds.nova.exception.CustomException;
import com.solverminds.nova.service.CustomerContractService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customer-contract")
public class CustomerContractController {
	 private static final Logger logger = LoggerFactory.getLogger(CustomerContractController.class);
	 
	 @Autowired 
	 CustomerContractService service;
	 
	 @PostMapping("/post")
	    @RolesAllowed("hasRole('ADMIN')")
	    public ResponseEntity<?> create(@Valid @RequestBody CustomerContractDto dto) throws CustomException {
	        logger.info("POST CustomerContract contractNo: {}", dto.getContractNo());
	        
	        CustomerContract saved = service.create(dto);
	        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	    }

	    @GetMapping("/{id}")
	    @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
	    public ResponseEntity<?> getById(@PathVariable Integer id) throws CustomException {
	        logger.info("GET CustomerContract by id: {}", id);
	        CustomerContractDto dto = service.getById(id);
	        return ResponseEntity.ok(dto);
	    }

	    @GetMapping("/all")
	    @RolesAllowed("hasRole('ADMIN')")
	    public ResponseEntity<?> getAll() {
	        logger.info("GET all CustomerContracts");
	        List<CustomerContractDto> list = service.getAll();
	        return ResponseEntity.ok(list);
	    }

	    @PutMapping("/{id}")
	    @PreAuthorize("hasRole('ADMIN')")
	    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody CustomerContractDto dto) throws CustomException {
	        logger.info("PUT update CustomerContract id: {}", id);
	        CustomerContract updated = service.update(id, dto);
	        return ResponseEntity.ok(updated);
	    }

}
