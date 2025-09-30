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
@Table(name = "commodity")
public class Commodity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(length = 50, nullable = false)
	private String contractNo;

	@Column(length = 50)
	private String className; // cannot use `class` keyword

	@Column(length = 100)
	private String commodity;

	@Column(length = 100)
	private String vizName;

	@Column(length = 20)
	private String amendmentNo;

	@Enumerated(EnumType.STRING)
	private CommodityStatus status;

	public enum CommodityStatus {
		PENDING, APPROVED, REJECTED
	}

	public Integer getId() {
		return id;
	}

	public String getContractNo() {
		return contractNo;
	}

	public String getClassName() {
		return className;
	}

	public String getCommodity() {
		return commodity;
	}

	public String getVizName() {
		return vizName;
	}

	public String getAmendmentNo() {
		return amendmentNo;
	}

	public CommodityStatus getStatus() {
		return status;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public void setClassName(String className) {
		this.className = className;
	}

	public void setCommodity(String commodity) {
		this.commodity = commodity;
	}

	public void setVizName(String vizName) {
		this.vizName = vizName;
	}

	public void setAmendmentNo(String amendmentNo) {
		this.amendmentNo = amendmentNo;
	}

	public void setStatus(CommodityStatus status) {
		this.status = status;
	}
	

}
