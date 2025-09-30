package com.solverminds.nova.dto;

import com.solverminds.nova.entity.RateItem.RateItemStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RateItemDto {
	private Integer id;

	@NotBlank(message = "contractNo is mandatory")
	private String contractNo;

	@NotNull(message = "itemNo is mandatory")
	private Integer itemNo;

	@NotBlank(message = "amendmentNo is mandatory")
	private String amendmentNo;

	private Float expdet;
	private Float expdettariff;
	private String expdetstatus;
	private Float expdemu;
	private Float expdemutariff;
	private String expdemstatus;
	private Float impdet;
	private Float impdettariff;
	private String impdetstatus;

	public Integer getId() {
		return id;
	}

	public String getContractNo() {
		return contractNo;
	}

	public Integer getItemNo() {
		return itemNo;
	}

	public String getAmendmentNo() {
		return amendmentNo;
	}

	public Float getExpdet() {
		return expdet;
	}

	public Float getExpdettariff() {
		return expdettariff;
	}

	public String getExpdetstatus() {
		return expdetstatus;
	}

	public Float getExpdemu() {
		return expdemu;
	}

	public Float getExpdemutariff() {
		return expdemutariff;
	}

	public String getExpdemstatus() {
		return expdemstatus;
	}

	public Float getImpdet() {
		return impdet;
	}

	public Float getImpdettariff() {
		return impdettariff;
	}

	public String getImpdetstatus() {
		return impdetstatus;
	}

	public Float getImpdemu() {
		return impdemu;
	}

	public Float getImpdemutariff() {
		return impdemutariff;
	}

	public String getImpdemstatus() {
		return impdemstatus;
	}

	public RateItemStatus getStatus() {
		return status;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public void setItemNo(Integer itemNo) {
		this.itemNo = itemNo;
	}

	public void setAmendmentNo(String amendmentNo) {
		this.amendmentNo = amendmentNo;
	}

	public void setExpdet(Float expdet) {
		this.expdet = expdet;
	}

	public void setExpdettariff(Float expdettariff) {
		this.expdettariff = expdettariff;
	}

	public void setExpdetstatus(String expdetstatus) {
		this.expdetstatus = expdetstatus;
	}

	public void setExpdemu(Float expdemu) {
		this.expdemu = expdemu;
	}

	public void setExpdemutariff(Float expdemutariff) {
		this.expdemutariff = expdemutariff;
	}

	public void setExpdemstatus(String expdemstatus) {
		this.expdemstatus = expdemstatus;
	}

	public void setImpdet(Float impdet) {
		this.impdet = impdet;
	}

	public void setImpdettariff(Float impdettariff) {
		this.impdettariff = impdettariff;
	}

	public void setImpdetstatus(String impdetstatus) {
		this.impdetstatus = impdetstatus;
	}

	public void setImpdemu(Float impdemu) {
		this.impdemu = impdemu;
	}

	public void setImpdemutariff(Float impdemutariff) {
		this.impdemutariff = impdemutariff;
	}

	public void setImpdemstatus(String impdemstatus) {
		this.impdemstatus = impdemstatus;
	}

	public void setStatus(RateItemStatus status) {
		this.status = status;
	}

	private Float impdemu;
	private Float impdemutariff;
	private String impdemstatus;
	private RateItemStatus status;

}
