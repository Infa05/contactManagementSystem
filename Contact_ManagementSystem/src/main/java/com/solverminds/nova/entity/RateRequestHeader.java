package com.solverminds.nova.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "rate_request_header")
public class RateRequestHeader {
	@Id
	@Column(name = "request_id", length = 20, nullable = false)
	private String requestId;

	@Column(name = "request_type", length = 50)
	private String requestType;

	@Column(name = "request_number", length = 50)
	private String requestNumber;

	@Column(name = "amendment_number")
	private Integer amendmentNumber;

	@Enumerated(EnumType.STRING) // Store enum name in DB
	@Column(name = "status", length = 20)
	private RequestStatus status;

	@Column(name = "contract_from")
	private LocalDate contractFrom;

	@Column(name = "contract_to")
	private LocalDate contractTo;

	@Column(name = "amendment_effective")
	private LocalDate amendmentEffective;

	@Column(name = "shipment_type", length = 30)
	private String shipmentType;

	@Column(name = "fmc_flag", length = 1)
	private String fmcFlag;

	@Column(name = "customer_code", length = 50)
	private String customerCode;

	@Column(name = "customer_name", length = 100)
	private String customerName;

	@Column(name = "created_by", length = 50)
	private String createdBy;

	@Column(name = "created_date")
	private LocalDateTime createdDate;

	@Column(name = "updated_by", length = 50)
	private String updatedBy;

	@Column(name = "updated_date")
	private LocalDateTime updatedDate;

	@Column(name = "sales_person", length = 100)
	private String salesPerson;

	@Column(name = "signatory_name", length = 150)
	private String signatoryName;

	@Column(name = "signatory_title", length = 150)
	private String signatoryTitle;

	@Column(name = "remarks", length = 500)
	private String remarks;

	@Column(name = "gri", length = 5)
	private String gri;

	@Column(name = "tariffno", length = 50)
	private String tariffNo;

	@Column(name = "mqc", length = 50)
	private String mqc;

	@Column(name = "submqc", length = 50)
	private String subMqc;

	@Column(name = "liqudation", length = 50)
	private String liqudation;

	public enum RequestStatus {
		PENDING, APPROVED, REJECTED, CANCELLED, ACTIVE, INACTIVE
	}

	public String getRequestId() {
		return requestId;
	}

	public String getRequestType() {
		return requestType;
	}

	public String getRequestNumber() {
		return requestNumber;
	}

	public Integer getAmendmentNumber() {
		return amendmentNumber;
	}

	public RequestStatus getStatus() {
		return status;
	}

	public LocalDate getContractFrom() {
		return contractFrom;
	}

	public LocalDate getContractTo() {
		return contractTo;
	}

	public LocalDate getAmendmentEffective() {
		return amendmentEffective;
	}

	public String getShipmentType() {
		return shipmentType;
	}

	public String getFmcFlag() {
		return fmcFlag;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public String getCustomerName() {
		return customerName;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public LocalDateTime getUpdatedDate() {
		return updatedDate;
	}

	public String getSalesPerson() {
		return salesPerson;
	}

	public String getSignatoryName() {
		return signatoryName;
	}

	public String getSignatoryTitle() {
		return signatoryTitle;
	}

	public String getRemarks() {
		return remarks;
	}

	public String getGri() {
		return gri;
	}

	public String getTariffNo() {
		return tariffNo;
	}

	public String getMqc() {
		return mqc;
	}

	public String getSubMqc() {
		return subMqc;
	}

	public String getLiqudation() {
		return liqudation;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	public void setRequestNumber(String requestNumber) {
		this.requestNumber = requestNumber;
	}

	public void setAmendmentNumber(Integer amendmentNumber) {
		this.amendmentNumber = amendmentNumber;
	}

	public void setStatus(RequestStatus status) {
		this.status = status;
	}

	public void setContractFrom(LocalDate contractFrom) {
		this.contractFrom = contractFrom;
	}

	public void setContractTo(LocalDate contractTo) {
		this.contractTo = contractTo;
	}

	public void setAmendmentEffective(LocalDate amendmentEffective) {
		this.amendmentEffective = amendmentEffective;
	}

	public void setShipmentType(String shipmentType) {
		this.shipmentType = shipmentType;
	}

	public void setFmcFlag(String fmcFlag) {
		this.fmcFlag = fmcFlag;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public void setUpdatedDate(LocalDateTime updatedDate) {
		this.updatedDate = updatedDate;
	}

	public void setSalesPerson(String salesPerson) {
		this.salesPerson = salesPerson;
	}

	public void setSignatoryName(String signatoryName) {
		this.signatoryName = signatoryName;
	}

	public void setSignatoryTitle(String signatoryTitle) {
		this.signatoryTitle = signatoryTitle;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public void setGri(String gri) {
		this.gri = gri;
	}

	public void setTariffNo(String tariffNo) {
		this.tariffNo = tariffNo;
	}

	public void setMqc(String mqc) {
		this.mqc = mqc;
	}

	public void setSubMqc(String subMqc) {
		this.subMqc = subMqc;
	}

	public void setLiqudation(String liqudation) {
		this.liqudation = liqudation;
	}
	

}
