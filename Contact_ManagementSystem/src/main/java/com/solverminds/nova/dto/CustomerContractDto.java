package com.solverminds.nova.dto;

import com.solverminds.nova.entity.CustomerContract.CustomerContractStatus;

import jakarta.validation.constraints.NotBlank;

public class CustomerContractDto {
	private Integer id;

	@NotBlank(message = "contractNo is mandatory")
	private String contractNo;

	private String custCode;
	private CustomerContractStatus status;
	private String amendmentNo;
	private String customerCategory;
	private String SH;
	private String CN;
	private String NT;
	private String FW;

	public Integer getId() {
		return id;
	}

	public String getContractNo() {
		return contractNo;
	}

	public String getCustCode() {
		return custCode;
	}

	public CustomerContractStatus getStatus() {
		return status;
	}

	public String getAmendmentNo() {
		return amendmentNo;
	}

	public String getCustomerCategory() {
		return customerCategory;
	}

	public String getSH() {
		return SH;
	}

	public String getCN() {
		return CN;
	}

	public String getNT() {
		return NT;
	}

	public String getFW() {
		return FW;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public void setCustCode(String custCode) {
		this.custCode = custCode;
	}

	public void setStatus(CustomerContractStatus status) {
		this.status = status;
	}

	public void setAmendmentNo(String amendmentNo) {
		this.amendmentNo = amendmentNo;
	}

	public void setCustomerCategory(String customerCategory) {
		this.customerCategory = customerCategory;
	}

	public void setSH(String sH) {
		SH = sH;
	}

	public void setCN(String cN) {
		CN = cN;
	}

	public void setNT(String nT) {
		NT = nT;
	}

	public void setFW(String fW) {
		FW = fW;
	}

}
