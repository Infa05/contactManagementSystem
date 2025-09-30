package com.solverminds.nova.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.solverminds.nova.entity.RateRequestHeader.RequestStatus;

import jakarta.validation.constraints.NotBlank;

public class RateRequestHeaderDto {
	@NotBlank(message = "Request ID is mandatory")
	private String requestId;

	@NotBlank(message = "Customer code is mandatory")
	private String customerCode;

	@NotBlank(message = "Customer name is mandatory")
	private String customerName;

	private String requestType;
	private String requestNumber;
	private Integer amendmentNumber;
	private RequestStatus status;
	private LocalDate contractFrom;
	private LocalDate contractTo;
	private LocalDate amendmentEffective;
	private String shipmentType;
	private String fmcFlag;
	private String createdBy;
	private LocalDateTime createdDate;
	private String updatedBy;
	private LocalDateTime updatedDate;
	private String salesPerson;
	private String signatoryName;
	private String signatoryTitle;
	private String remarks;
	private String gri;
	private String tariffNo;
	private String mqc;
	private String subMqc;
	private String liqudation;
	
	public String getRequestId() {
		return requestId;
	}
	public String getCustomerCode() {
		return customerCode;
	}
	public String getCustomerName() {
		return customerName;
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
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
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
