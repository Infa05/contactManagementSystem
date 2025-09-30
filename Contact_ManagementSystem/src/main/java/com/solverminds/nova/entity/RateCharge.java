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
@Table(name = "rate_charge")
public class RateCharge {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(length = 20, nullable = false)
	private String contractNo;

	@Column(length = 3, nullable = false)
	private String chargecode;

	@Column(nullable = false)
	private Float amt;

	@Column(length = 5)
	private String amendmentNo;

	@Enumerated(EnumType.STRING)
	private RateChargeStatus status;

	@Column(length = 3)
	private String currency;

	@Column(length = 20)
	private String eqpType;

	@Column(length = 1)
	private String soc;

	@Column(length = 1)
	private String nor;

	@Column(length = 5)
	private String origin;

	@Column(length = 5)
	private String delivery;

	@Column(length = 4)
	private String className; // 'class' keyword avoided

	@Column(length = 75)
	private String tservice;

	@Column(length = 3)
	private String reqtype;

	@Column(length = 5)
	private String pol;

	@Column(length = 5)
	private String pod;

	public enum RateChargeStatus {
		PENDING, APPROVED, REJECTED, CANCELLED

	}

	public Integer getId() {
		return id;
	}

	public String getContractNo() {
		return contractNo;
	}

	public String getChargecode() {
		return chargecode;
	}

	public Float getAmt() {
		return amt;
	}

	public String getAmendmentNo() {
		return amendmentNo;
	}

	public RateChargeStatus getStatus() {
		return status;
	}

	public String getCurrency() {
		return currency;
	}

	public String getEqpType() {
		return eqpType;
	}

	public String getSoc() {
		return soc;
	}

	public String getNor() {
		return nor;
	}

	public String getOrigin() {
		return origin;
	}

	public String getDelivery() {
		return delivery;
	}

	public String getClassName() {
		return className;
	}

	public String getTservice() {
		return tservice;
	}

	public String getReqtype() {
		return reqtype;
	}

	public String getPol() {
		return pol;
	}

	public String getPod() {
		return pod;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public void setChargecode(String chargecode) {
		this.chargecode = chargecode;
	}

	public void setAmt(Float amt) {
		this.amt = amt;
	}

	public void setAmendmentNo(String amendmentNo) {
		this.amendmentNo = amendmentNo;
	}

	public void setStatus(RateChargeStatus status) {
		this.status = status;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public void setEqpType(String eqpType) {
		this.eqpType = eqpType;
	}

	public void setSoc(String soc) {
		this.soc = soc;
	}

	public void setNor(String nor) {
		this.nor = nor;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public void setDelivery(String delivery) {
		this.delivery = delivery;
	}

	public void setClassName(String className) {
		this.className = className;
	}

	public void setTservice(String tservice) {
		this.tservice = tservice;
	}

	public void setReqtype(String reqtype) {
		this.reqtype = reqtype;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}
	
	

}
