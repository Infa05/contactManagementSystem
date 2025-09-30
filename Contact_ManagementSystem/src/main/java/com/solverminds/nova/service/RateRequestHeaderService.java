package com.solverminds.nova.service;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.solverminds.nova.dto.RateRequestHeaderDto;
import com.solverminds.nova.entity.RateRequestHeader;
import com.solverminds.nova.entity.RateRequestHeader.RequestStatus;
import com.solverminds.nova.exception.CustomException;
import com.solverminds.nova.repository.RateRequestHeaderRepository;

@Service
public class RateRequestHeaderService {
	private static final Logger logger = LoggerFactory.getLogger(RateRequestHeaderService.class);
	@Autowired
	RateRequestHeaderRepository repository;

	public RateRequestHeader create(RateRequestHeaderDto dto) throws CustomException {
		logger.info("Creating RateRequestHeader: {}", dto.getRequestId());

		// Mandatory field check
		if (dto.getRequestId() == null || dto.getCustomerCode() == null || dto.getCustomerName() == null) {
			throw new CustomException("Mandatory fields missing: requestId, customerCode, customerName");
		}

		RateRequestHeader entity = mapToEntity(dto);
		RateRequestHeader saved = repository.save(entity);

		logger.info("Saved RateRequestHeader: {}", saved.getRequestId());
		return saved;
	}

	private RateRequestHeader mapToEntity(RateRequestHeaderDto dto) {
		RateRequestHeader entity = new RateRequestHeader();
		entity.setRequestId(dto.getRequestId());
		entity.setCustomerCode(dto.getCustomerCode());
		entity.setCustomerName(dto.getCustomerName());
		entity.setRequestType(dto.getRequestType());
		entity.setRequestNumber(dto.getRequestNumber());
		entity.setStatus(dto.getStatus() != null ? dto.getStatus() : RequestStatus.PENDING);
		entity.setContractFrom(dto.getContractFrom());
		entity.setContractTo(dto.getContractTo());
		entity.setAmendmentNumber(dto.getAmendmentNumber());
		entity.setAmendmentEffective(dto.getAmendmentEffective());
		entity.setShipmentType(dto.getShipmentType());
		entity.setFmcFlag(dto.getFmcFlag());
		entity.setCreatedBy(dto.getCreatedBy());
		entity.setCreatedDate(dto.getCreatedDate());
		entity.setUpdatedBy(dto.getUpdatedBy());
		entity.setUpdatedDate(dto.getUpdatedDate());
		entity.setSalesPerson(dto.getSalesPerson());
		entity.setSignatoryName(dto.getSignatoryName());
		entity.setSignatoryTitle(dto.getSignatoryTitle());
		entity.setRemarks(dto.getRemarks());
		entity.setGri(dto.getGri());
		entity.setTariffNo(dto.getTariffNo());
		entity.setMqc(dto.getMqc());
		entity.setSubMqc(dto.getSubMqc());
		entity.setLiqudation(dto.getLiqudation());
		return entity;
	}
	
	public RateRequestHeaderDto getById(String requestId) throws CustomException {
        return repository.findById(requestId)
                .map(this::mapToDto)
                .orElseThrow(() -> new CustomException("RateRequestHeader not found with id: " + requestId));
    }

    public List<RateRequestHeaderDto> getAll() {
        return repository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }
    private RateRequestHeaderDto mapToDto(RateRequestHeader entity){
        RateRequestHeaderDto dto = new RateRequestHeaderDto();
        dto.setRequestId(entity.getRequestId());
        dto.setCustomerCode(entity.getCustomerCode());
        dto.setCustomerName(entity.getCustomerName());
        dto.setRequestType(entity.getRequestType());
        dto.setRequestNumber(entity.getRequestNumber());
        dto.setStatus(entity.getStatus());
        dto.setContractFrom(entity.getContractFrom());
        dto.setContractTo(entity.getContractTo());
        dto.setAmendmentNumber(entity.getAmendmentNumber());
        dto.setAmendmentEffective(entity.getAmendmentEffective());
        dto.setShipmentType(entity.getShipmentType());
        dto.setFmcFlag(entity.getFmcFlag());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setCreatedDate(entity.getCreatedDate());
        dto.setUpdatedBy(entity.getUpdatedBy());
        dto.setUpdatedDate(entity.getUpdatedDate());
        dto.setSalesPerson(entity.getSalesPerson());
        dto.setSignatoryName(entity.getSignatoryName());
        dto.setSignatoryTitle(entity.getSignatoryTitle());
        dto.setRemarks(entity.getRemarks());
        dto.setGri(entity.getGri());
        dto.setTariffNo(entity.getTariffNo());
        dto.setMqc(entity.getMqc());
        dto.setSubMqc(entity.getSubMqc());
        dto.setLiqudation(entity.getLiqudation());
        return dto;
    }
	
	public RateRequestHeader update(String requestId, RateRequestHeaderDto dto) throws CustomException {
        RateRequestHeader existing = repository.findById(requestId)
                .orElseThrow(() -> new CustomException("RateRequestHeader not found with id: " + requestId));

        logger.info("Updating RateRequestHeader: {}", requestId);

        // Update only non-null fields
        if(dto.getCustomerCode()!=null) existing.setCustomerCode(dto.getCustomerCode());
        if(dto.getCustomerName()!=null) existing.setCustomerName(dto.getCustomerName());
        if(dto.getStatus()!=null) existing.setStatus(dto.getStatus());
        if(dto.getRequestType()!=null) existing.setRequestType(dto.getRequestType());
        // Add other fields similarly…

        return repository.save(existing);
    }


}
