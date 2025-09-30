package com.solverminds.nova.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.solverminds.nova.dto.RateChargeDto;
import com.solverminds.nova.entity.RateCharge;
import com.solverminds.nova.entity.RateCharge.RateChargeStatus;
import com.solverminds.nova.exception.CustomException;
import com.solverminds.nova.repository.RateChargeRepository;

@Service
public class RateChargeService {
	private static final Logger logger = LoggerFactory.getLogger(RateChargeService.class);
	@Autowired
	RateChargeRepository repository;

	public RateCharge create(RateChargeDto dto) throws CustomException {
		logger.info("Creating RateCharge contractNo: {}", dto.getContractNo());

		if (dto.getContractNo() == null)
			throw new CustomException("Mandatory field missing: contractNo");
		if (dto.getChargecode() == null)
			throw new CustomException("Mandatory field missing: chargecode");
		if (dto.getAmt() == null)
			throw new CustomException("Mandatory field missing: amt");

		RateCharge entity = mapToEntity(dto);
		RateCharge saved = repository.save(entity);
		logger.info("Saved RateCharge id: {}", saved.getId());
		return saved;
	}

	public RateChargeDto getById(Integer id) throws CustomException {
		return repository.findById(id).map(this::mapToDto).orElseThrow(() -> {
			logger.error("RateCharge not found with id: {}", id);
			return new CustomException("RateCharge not found with id: " + id);
		});
	}

	public List<RateChargeDto> getAll() {
		logger.info("Fetching all RateCharges");
		return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
	}

	public RateCharge update(Integer id, RateChargeDto dto) throws CustomException {
		RateCharge existing = repository.findById(id)
				.orElseThrow(() -> new CustomException("RateCharge not found with id: " + id));

		logger.info("Updating RateCharge id: {}", id);

		if (dto.getContractNo() != null)
			existing.setContractNo(dto.getContractNo());
		if (dto.getChargecode() != null)
			existing.setChargecode(dto.getChargecode());
		if (dto.getAmt() != null)
			existing.setAmt(dto.getAmt());
		if (dto.getAmendmentNo() != null)
			existing.setAmendmentNo(dto.getAmendmentNo());
		if (dto.getStatus() != null)
			existing.setStatus(dto.getStatus());
		if (dto.getCurrency() != null)
			existing.setCurrency(dto.getCurrency());
		if (dto.getEqpType() != null)
			existing.setEqpType(dto.getEqpType());
		if (dto.getSoc() != null)
			existing.setSoc(dto.getSoc());
		if (dto.getNor() != null)
			existing.setNor(dto.getNor());
		if (dto.getOrigin() != null)
			existing.setOrigin(dto.getOrigin());
		if (dto.getDelivery() != null)
			existing.setDelivery(dto.getDelivery());
		if (dto.getClassName() != null)
			existing.setClassName(dto.getClassName());
		if (dto.getTservice() != null)
			existing.setTservice(dto.getTservice());
		if (dto.getReqtype() != null)
			existing.setReqtype(dto.getReqtype());
		if (dto.getPol() != null)
			existing.setPol(dto.getPol());
		if (dto.getPod() != null)
			existing.setPod(dto.getPod());

		return repository.save(existing);
	}

	private RateCharge mapToEntity(RateChargeDto dto) {
		RateCharge entity = new RateCharge();
		entity.setContractNo(dto.getContractNo());
		entity.setChargecode(dto.getChargecode());
		entity.setAmt(dto.getAmt());
		entity.setAmendmentNo(dto.getAmendmentNo());
		entity.setStatus(dto.getStatus() != null ? dto.getStatus() : RateChargeStatus.PENDING);
		entity.setCurrency(dto.getCurrency());
		entity.setEqpType(dto.getEqpType());
		entity.setSoc(dto.getSoc());
		entity.setNor(dto.getNor());
		entity.setOrigin(dto.getOrigin());
		entity.setDelivery(dto.getDelivery());
		entity.setClassName(dto.getClassName());
		entity.setTservice(dto.getTservice());
		entity.setReqtype(dto.getReqtype());
		entity.setPol(dto.getPol());
		entity.setPod(dto.getPod());
		return entity;
	}

	private RateChargeDto mapToDto(RateCharge entity) {
		RateChargeDto dto = new RateChargeDto();
		dto.setId(entity.getId());
		dto.setContractNo(entity.getContractNo());
		dto.setChargecode(entity.getChargecode());
		dto.setAmt(entity.getAmt());
		dto.setAmendmentNo(entity.getAmendmentNo());
		dto.setStatus(entity.getStatus());
		dto.setCurrency(entity.getCurrency());
		dto.setEqpType(entity.getEqpType());
		dto.setSoc(entity.getSoc());
		dto.setNor(entity.getNor());
		dto.setOrigin(entity.getOrigin());
		dto.setDelivery(entity.getDelivery());
		dto.setClassName(entity.getClassName());
		dto.setTservice(entity.getTservice());
		dto.setReqtype(entity.getReqtype());
		dto.setPol(entity.getPol());
		dto.setPod(entity.getPod());
		return dto;
	}

}
