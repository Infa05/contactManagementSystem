package com.solverminds.nova.dto;

import com.solverminds.nova.entity.RateCharge.RateChargeStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RateChargeDto {
	 private Integer id;

	    @NotBlank(message = "contractNo is mandatory")
	    private String contractNo;

	    @NotBlank(message = "chargecode is mandatory")
	    private String chargecode;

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
		@NotNull(message = "amt is mandatory")
	    private Float amt;

	    private String amendmentNo;

	    private RateChargeStatus status;

	    private String currency;
	    private String eqpType;
	    private String soc;
	    private String nor;
	    private String origin;
	    private String delivery;
	    private String className;
	    private String tservice;
	    private String reqtype;
	    private String pol;
	    private String pod;
	    
	    


}
