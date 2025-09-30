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
@Table(name = "customer_contract")
public class CustomerContract {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(length = 50, nullable = false)
	private String contractNo;

	@Column(length = 50)
	private String custCode;

	@Enumerated(EnumType.STRING)
	private CustomerContractStatus status;

	@Column(length = 20)
	private String amendmentNo;

	@Column(length = 100)
	private String customerCategory;

	@Column(length = 1)
	private String SH;

	@Column(length = 1)
	private String CN;

	@Column(length = 1)
	private String NT;

	@Column(length = 1)
	private String FW;

	public enum CustomerContractStatus {
		PENDING, APPROVED, REJECTED, CANCELLED
	}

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
