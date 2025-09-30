package com.solverminds.nova.service;


import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.solverminds.nova.dto.CustomerContractDto;
import com.solverminds.nova.entity.CustomerContract;
import com.solverminds.nova.entity.CustomerContract.CustomerContractStatus;
import com.solverminds.nova.exception.CustomException;
import com.solverminds.nova.repository.CustomerContractRepository;


@Service
public class CustomerContractService {
	 private static final Logger logger = LoggerFactory.getLogger(CustomerContractService.class);
	 
	 @Autowired
	 CustomerContractRepository repository;
	 
	   public CustomerContract create(CustomerContractDto dto) throws CustomException {
	        logger.info("Creating CustomerContract: {}", dto.getContractNo());

	        if(dto.getContractNo() == null){
	            logger.error("Mandatory field missing: contractNo");
	            throw new CustomException("Mandatory field missing: contractNo");
	        }

	        CustomerContract entity = mapToEntity(dto);
	        CustomerContract saved = repository.save(entity);
	        logger.info("Saved CustomerContract id: {}", saved.getId());
	        return saved;
	    }

	    public CustomerContractDto getById(Integer id) throws CustomException {
	        return repository.findById(id)
	                .map(this::mapToDto)
	                .orElseThrow(() -> {
	                    logger.error("CustomerContract not found with id: {}", id);
	                    return new CustomException("CustomerContract not found with id: " + id);
	                });
	    }

	    public List<CustomerContractDto> getAll() {
	        logger.info("Fetching all CustomerContracts");
	        return repository.findAll().stream()
	                .map(this::mapToDto)
	                .collect(Collectors.toList());
	    }

	    public CustomerContract update(Integer id, CustomerContractDto dto) throws CustomException {
	        CustomerContract existing = repository.findById(id)
	                .orElseThrow(() -> new CustomException("CustomerContract not found with id: " + id));

	        logger.info("Updating CustomerContract id: {}", id);

	        if(dto.getContractNo() != null) existing.setContractNo(dto.getContractNo());
	        if(dto.getCustCode() != null) existing.setCustCode(dto.getCustCode());
	        if(dto.getStatus() != null) existing.setStatus(dto.getStatus());
	        if(dto.getAmendmentNo() != null) existing.setAmendmentNo(dto.getAmendmentNo());
	        if(dto.getCustomerCategory() != null) existing.setCustomerCategory(dto.getCustomerCategory());
	        if(dto.getSH() != null) existing.setSH(dto.getSH());
	        if(dto.getCN() != null) existing.setCN(dto.getCN());
	        if(dto.getNT() != null) existing.setNT(dto.getNT());
	        if(dto.getFW() != null) existing.setFW(dto.getFW());

	        return repository.save(existing);
	    }

	    private CustomerContract mapToEntity(CustomerContractDto dto){
	        CustomerContract entity = new CustomerContract();
	        entity.setContractNo(dto.getContractNo());
	        entity.setCustCode(dto.getCustCode());
	        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : CustomerContractStatus.PENDING);
	        entity.setAmendmentNo(dto.getAmendmentNo());
	        entity.setCustomerCategory(dto.getCustomerCategory());
	        entity.setSH(dto.getSH());
	        entity.setCN(dto.getCN());
	        entity.setNT(dto.getNT());
	        entity.setFW(dto.getFW());
	        return entity;
	    }

	    private CustomerContractDto mapToDto(CustomerContract entity){
	        CustomerContractDto dto = new CustomerContractDto();
	        dto.setId(entity.getId());
	        dto.setContractNo(entity.getContractNo());
	        dto.setCustCode(entity.getCustCode());
	        dto.setStatus(entity.getStatus());
	        dto.setAmendmentNo(entity.getAmendmentNo());
	        dto.setCustomerCategory(entity.getCustomerCategory());
	        dto.setSH(entity.getSH());
	        dto.setCN(entity.getCN());
	        dto.setNT(entity.getNT());
	        dto.setFW(entity.getFW());
	        return dto;
	    }
	    

}
