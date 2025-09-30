package com.solverminds.nova.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.solverminds.nova.dto.CommodityDto;
import com.solverminds.nova.entity.Commodity;
import com.solverminds.nova.entity.Commodity.CommodityStatus;
import com.solverminds.nova.exception.CustomException;
import com.solverminds.nova.repository.CommodityRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommodityService {
	 private static final Logger logger = LoggerFactory.getLogger(CommodityService.class);
	 
	 @Autowired
	 CommodityRepository repository;
	 
	  public Commodity create(CommodityDto dto) throws CustomException {
	        logger.info("Creating Commodity with contractNo: {}", dto.getContractNo());

	        if(dto.getContractNo() == null){
	            logger.error("Mandatory field missing: contractNo");
	            throw new CustomException("Mandatory field missing: contractNo");
	        }

	        Commodity entity = mapToEntity(dto);
	        Commodity saved = repository.save(entity);

	        logger.info("Saved Commodity with id: {}", saved.getId());
	        return saved;
	    }

	    public CommodityDto getById(Integer id) throws CustomException {
	        return repository.findById(id)
	                .map(this::mapToDto)
	                .orElseThrow(() -> {
	                    logger.error("Commodity not found with id: {}", id);
	                    return new CustomException("Commodity not found with id: " + id);
	                });
	    }

	    public List<CommodityDto> getAll() {
	        logger.info("Fetching all commodities");
	        return repository.findAll().stream()
	                .map(this::mapToDto)
	                .collect(Collectors.toList());
	    }

	    public Commodity update(Integer id, CommodityDto dto) throws CustomException {
	        Commodity existing = repository.findById(id)
	                .orElseThrow(() -> new CustomException("Commodity not found with id: " + id));

	        logger.info("Updating Commodity with id: {}", id);

	        if(dto.getContractNo() != null) existing.setContractNo(dto.getContractNo());
	        if(dto.getClassName() != null) existing.setClassName(dto.getClassName());
	        if(dto.getCommodity() != null) existing.setCommodity(dto.getCommodity());
	        if(dto.getVizName() != null) existing.setVizName(dto.getVizName());
	        if(dto.getAmendmentNo() != null) existing.setAmendmentNo(dto.getAmendmentNo());
	        if(dto.getStatus() != null) existing.setStatus(dto.getStatus());

	        return repository.save(existing);
	    }

	    private Commodity mapToEntity(CommodityDto dto){
	        Commodity entity = new Commodity();
	        entity.setContractNo(dto.getContractNo());
	        entity.setClassName(dto.getClassName());
	        entity.setCommodity(dto.getCommodity());
	        entity.setVizName(dto.getVizName());
	        entity.setAmendmentNo(dto.getAmendmentNo());
	        entity.setStatus(dto.getStatus() != null ? dto.getStatus() : CommodityStatus.PENDING);
	        return entity;
	    }

	    private CommodityDto mapToDto(Commodity entity){
	        CommodityDto dto = new CommodityDto();
	        dto.setId(entity.getId());
	        dto.setContractNo(entity.getContractNo());
	        dto.setClassName(entity.getClassName());
	        dto.setCommodity(entity.getCommodity());
	        dto.setVizName(entity.getVizName());
	        dto.setAmendmentNo(entity.getAmendmentNo());
	        dto.setStatus(entity.getStatus());
	        return dto;
	    }

}
