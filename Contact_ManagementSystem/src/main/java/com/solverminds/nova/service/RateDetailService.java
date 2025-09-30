package com.solverminds.nova.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.solverminds.nova.dto.RateDetailDto;
import com.solverminds.nova.entity.RateDetail;
import com.solverminds.nova.exception.CustomException;
import com.solverminds.nova.repository.RateDetailRepository;

@Service
public class RateDetailService {
	private static final Logger logger = LoggerFactory.getLogger(RateDetailService.class);
	@Autowired
	RateDetailRepository repository;

	public RateDetail create(RateDetailDto dto) throws CustomException {
		logger.info("Creating RateDetail contractNo: {}", dto.getContractNo());

		if (dto.getContractNo() == null) {
			logger.error("Mandatory field missing: contractNo");
			throw new CustomException("Mandatory field missing: contractNo");
		}

		RateDetail entity = mapToEntity(dto);
		RateDetail saved = repository.save(entity);
		logger.info("Saved RateDetail id: {}", saved.getId());
		return saved;
	}

	public RateDetailDto getById(Integer id) throws CustomException {
		return repository.findById(id).map(this::mapToDto).orElseThrow(() -> {
			logger.error("RateDetail not found with id: {}", id);
			return new CustomException("RateDetail not found with id: " + id);
		});
	}

	public List<RateDetailDto> getAll() {
		logger.info("Fetching all RateDetails");
		return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
	}

	public RateDetail update(Integer id, RateDetailDto dto) throws CustomException {
		RateDetail existing = repository.findById(id)
				.orElseThrow(() -> new CustomException("RateDetail not found with id: " + id));

		logger.info("Updating RateDetail id: {}", id);
		return repository.save(existing);
	}

	private RateDetail mapToEntity(RateDetailDto dto) {
		RateDetail entity = new RateDetail();
		entity.setContractNo(dto.getContractNo());
		entity.setAmendmentNo(dto.getAmendmentNo());
		entity.setOrigin(dto.getOrigin());
		entity.setPol(dto.getPol());
		entity.setPod(dto.getPod());
		entity.setDelivery(dto.getDelivery());
		entity.setClassName(dto.getClassName());
		entity.setTos(dto.getTos());
		entity.setTransportSvc(dto.getTransportSvc());
		entity.setOfferAllIn(dto.getOfferAllIn());
		entity.setAmount(dto.getAmount());
		entity.setCurrency(dto.getCurrency());
		entity.setTariff(dto.getTariff());
		entity.setBaseRate(dto.getBaseRate());
		entity.setTotalFreight(dto.getTotalFreight());
		entity.setQuantity(dto.getQuantity());
		entity.setGrossWeightMT(dto.getGrossWeightMT());
		entity.setTotalSurcharge(dto.getTotalSurcharge());
		entity.setValidFrom(dto.getValidFrom());
		entity.setValidTo(dto.getValidTo());
		entity.setMode(dto.getMode());
		entity.setRateNoteNo(dto.getRateNoteNo());
		entity.setDescription(dto.getDescription());
		entity.setSoc(dto.getSoc());
		entity.setNor(dto.getNor());
		entity.setEquipmentType(dto.getEquipmentType());
		entity.setOogLength(dto.getOogLength());
		entity.setOogWidth(dto.getOogWidth());
		entity.setOogHeight(dto.getOogHeight());
		entity.setOogAfter(dto.getOogAfter());
		entity.setOogForward(dto.getOogForward());
		entity.setOogRight(dto.getOogRight());
		entity.setOogLeft(dto.getOogLeft());
		entity.setOogTop(dto.getOogTop());
		entity.setOogWeight(dto.getOogWeight());
		entity.setOogEquipment(dto.getOogEquipment());
		entity.setOogSlotLoss(dto.getOogSlotLoss());
		return entity;
	}

	private RateDetailDto mapToDto(RateDetail entity) {
		RateDetailDto dto = new RateDetailDto();
		dto.setId(entity.getId());
		dto.setContractNo(entity.getContractNo());
		dto.setAmendmentNo(entity.getAmendmentNo());
		dto.setOrigin(entity.getOrigin());
		dto.setPol(entity.getPol());
		dto.setPod(entity.getPod());
		dto.setDelivery(entity.getDelivery());
		dto.setClassName(entity.getClassName());
		dto.setTos(entity.getTos());
		dto.setTransportSvc(entity.getTransportSvc());
		dto.setOfferAllIn(entity.getOfferAllIn());
		dto.setAmount(entity.getAmount());
		dto.setCurrency(entity.getCurrency());
		dto.setTariff(entity.getTariff());
		dto.setBaseRate(entity.getBaseRate());
		dto.setTotalFreight(entity.getTotalFreight());
		dto.setQuantity(entity.getQuantity());
		dto.setGrossWeightMT(entity.getGrossWeightMT());
		dto.setTotalSurcharge(entity.getTotalSurcharge());
		dto.setValidFrom(entity.getValidFrom());
		dto.setValidTo(entity.getValidTo());
		dto.setMode(entity.getMode());
		dto.setRateNoteNo(entity.getRateNoteNo());
		dto.setDescription(entity.getDescription());
		dto.setSoc(entity.getSoc());
		dto.setNor(entity.getNor());
		dto.setEquipmentType(entity.getEquipmentType());
		dto.setOogLength(entity.getOogLength());
		dto.setOogWidth(entity.getOogWidth());
		dto.setOogHeight(entity.getOogHeight());
		dto.setOogAfter(entity.getOogAfter());
		dto.setOogForward(entity.getOogForward());
		dto.setOogRight(entity.getOogRight());
		dto.setOogLeft(entity.getOogLeft());
		dto.setOogTop(entity.getOogTop());
		dto.setOogWeight(entity.getOogWeight());
		dto.setOogEquipment(entity.getOogEquipment());
		dto.setOogSlotLoss(entity.getOogSlotLoss());
		return dto;
	}

}
