package com.solverminds.nova.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.solverminds.nova.dto.RateItemDto;
import com.solverminds.nova.entity.RateItem;
import com.solverminds.nova.entity.RateItem.RateItemStatus;
import com.solverminds.nova.exception.CustomException;
import com.solverminds.nova.repository.RateItemRepository;

@Service
public class RateItemService {
	private static final Logger logger = LoggerFactory.getLogger(RateItemService.class);
	@Autowired
	RateItemRepository repository;

	public RateItem create(RateItemDto dto) throws CustomException {
		logger.info("Creating RateItem contractNo: {}", dto.getContractNo());

		if (dto.getContractNo() == null) {
			logger.error("Mandatory field missing: contractNo");
			throw new CustomException("Mandatory field missing: contractNo");
		}
		if (dto.getItemNo() == null) {
			logger.error("Mandatory field missing: itemNo");
			throw new CustomException("Mandatory field missing: itemNo");
		}
		if (dto.getAmendmentNo() == null) {
			logger.error("Mandatory field missing: amendmentNo");
			throw new CustomException("Mandatory field missing: amendmentNo");
		}

		RateItem entity = mapToEntity(dto);
		RateItem saved = repository.save(entity);
		logger.info("Saved RateItem id: {}", saved.getId());
		return saved;
	}

	public RateItemDto getById(Integer id) throws CustomException {
		return repository.findById(id).map(this::mapToDto).orElseThrow(() -> {
			logger.error("RateItem not found with id: {}", id);
			return new CustomException("RateItem not found with id: " + id);
		});
	}

	public List<RateItemDto> getAll() {
		logger.info("Fetching all RateItems");
		return repository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
	}

	public RateItem update(Integer id, RateItemDto dto) throws CustomException {
		RateItem existing = repository.findById(id)
				.orElseThrow(() -> new CustomException("RateItem not found with id: " + id));

		logger.info("Updating RateItem id: {}", id);

		if (dto.getContractNo() != null)
			existing.setContractNo(dto.getContractNo());
		if (dto.getItemNo() != null)
			existing.setItemNo(dto.getItemNo());
		if (dto.getAmendmentNo() != null)
			existing.setAmendmentNo(dto.getAmendmentNo());
		if (dto.getExpdet() != null)
			existing.setExpdet(dto.getExpdet());
		if (dto.getExpdettariff() != null)
			existing.setExpdettariff(dto.getExpdettariff());
		if (dto.getExpdetstatus() != null)
			existing.setExpdetstatus(dto.getExpdetstatus());
		if (dto.getExpdemu() != null)
			existing.setExpdemu(dto.getExpdemu());
		if (dto.getExpdemutariff() != null)
			existing.setExpdemutariff(dto.getExpdemutariff());
		if (dto.getExpdemstatus() != null)
			existing.setExpdemstatus(dto.getExpdemstatus());
		if (dto.getImpdet() != null)
			existing.setImpdet(dto.getImpdet());
		if (dto.getImpdettariff() != null)
			existing.setImpdettariff(dto.getImpdettariff());
		if (dto.getImpdetstatus() != null)
			existing.setImpdetstatus(dto.getImpdetstatus());
		if (dto.getImpdemu() != null)
			existing.setImpdemu(dto.getImpdemu());
		if (dto.getImpdemutariff() != null)
			existing.setImpdemutariff(dto.getImpdemutariff());
		if (dto.getImpdemstatus() != null)
			existing.setImpdemstatus(dto.getImpdemstatus());
		if (dto.getStatus() != null)
			existing.setStatus(dto.getStatus());

		return repository.save(existing);
	}

	private RateItem mapToEntity(RateItemDto dto) {
		RateItem entity = new RateItem();
		entity.setContractNo(dto.getContractNo());
		entity.setItemNo(dto.getItemNo());
		entity.setAmendmentNo(dto.getAmendmentNo());
		entity.setExpdet(dto.getExpdet());
		entity.setExpdettariff(dto.getExpdettariff());
		entity.setExpdetstatus(dto.getExpdetstatus());
		entity.setExpdemu(dto.getExpdemu());
		entity.setExpdemutariff(dto.getExpdemutariff());
		entity.setExpdemstatus(dto.getExpdemstatus());
		entity.setImpdet(dto.getImpdet());
		entity.setImpdettariff(dto.getImpdettariff());
		entity.setImpdetstatus(dto.getImpdetstatus());
		entity.setImpdemu(dto.getImpdemu());
		entity.setImpdemutariff(dto.getImpdemutariff());
		entity.setImpdemstatus(dto.getImpdemstatus());
		entity.setStatus(dto.getStatus() != null ? dto.getStatus() : RateItemStatus.PENDING);
		return entity;
	}

	private RateItemDto mapToDto(RateItem entity) {
		RateItemDto dto = new RateItemDto();
		dto.setId(entity.getId());
		dto.setContractNo(entity.getContractNo());
		dto.setItemNo(entity.getItemNo());
		dto.setAmendmentNo(entity.getAmendmentNo());
		dto.setExpdet(entity.getExpdet());
		dto.setExpdettariff(entity.getExpdettariff());
		dto.setExpdetstatus(entity.getExpdetstatus());
		dto.setExpdemu(entity.getExpdemu());
		dto.setExpdemutariff(entity.getExpdemutariff());
		dto.setExpdemstatus(entity.getExpdemstatus());
		dto.setImpdet(entity.getImpdet());
		dto.setImpdettariff(entity.getImpdettariff());
		dto.setImpdetstatus(entity.getImpdetstatus());
		dto.setImpdemu(entity.getImpdemu());
		dto.setImpdemutariff(entity.getImpdemutariff());
		dto.setImpdemstatus(entity.getImpdemstatus());
		dto.setStatus(entity.getStatus());
		return dto;
	}
}
