package com.solverminds.nova.dto;

import com.solverminds.nova.entity.Commodity.CommodityStatus;

import jakarta.validation.constraints.NotBlank;

public class CommodityDto {
	private Integer id;

	@NotBlank(message = "contractNo is mandatory")
	private String contractNo;

	private String className;
	private String commodity;
	private String vizName;
	private String amendmentNo;
	private CommodityStatus status;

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
