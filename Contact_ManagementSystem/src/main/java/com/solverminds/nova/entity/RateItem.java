package com.solverminds.nova.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "rate_item")
public class RateItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(length = 50, nullable = false)
	private String contractNo;

	@Column(nullable = false)
	private Integer itemNo;

	@Column(length = 5, nullable = false)
	private String amendmentNo;

	private Float expdet;
	private Float expdettariff;

	@Column(length = 20)
	private String expdetstatus;

	private Float expdemu;
	private Float expdemutariff;

	@Column(length = 20)
	private String expdemstatus;

	private Float impdet;
	private Float impdettariff;

	@Column(length = 20)
	private String impdetstatus;

	private Float impdemu;
	private Float impdemutariff;

	@Column(length = 20)
	private String impdemstatus;

	@Enumerated(EnumType.STRING)
	private RateItemStatus status;

	public enum RateItemStatus {
		PENDING, APPROVED, REJECTED, CANCELLED
	}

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

}
