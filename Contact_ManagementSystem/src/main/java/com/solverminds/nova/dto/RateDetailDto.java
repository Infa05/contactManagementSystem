package com.solverminds.nova.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;

public class RateDetailDto {

	private Integer id;

	@NotBlank(message = "contractNo is mandatory")
	private String contractNo;

	private String amendmentNo;
	private String origin;
	private String pol;
	private String pod;
	private String delivery;
	private String className;
	private String tos;
	private String transportSvc;
	private String offerAllIn;
	private float amount;
	private String currency;
	private String tariff;
	private float baseRate;
	private float totalFreight;
	private float quantity;
	private float grossWeightMT;
	private float totalSurcharge;
	private LocalDate validFrom;
	private LocalDate validTo;
	private String mode;
	private String rateNoteNo;
	private String description;
	private String soc;
	private String nor;
	private String equipmentType;
	private float oogLength;
	private float oogWidth;
	private float oogHeight;
	private float oogAfter;
	private float oogForward;
	private float oogRight;
	private float oogLeft;
	private float oogTop;
	private float oogWeight;
	private String oogEquipment;
	private float oogSlotLoss;

	public Integer getId() {
		return id;
	}

	public String getContractNo() {
		return contractNo;
	}

	public String getAmendmentNo() {
		return amendmentNo;
	}

	public String getOrigin() {
		return origin;
	}

	public String getPol() {
		return pol;
	}

	public String getPod() {
		return pod;
	}

	public String getDelivery() {
		return delivery;
	}

	public String getClassName() {
		return className;
	}

	public String getTos() {
		return tos;
	}

	public String getTransportSvc() {
		return transportSvc;
	}

	public String getOfferAllIn() {
		return offerAllIn;
	}

	public float getAmount() {
		return amount;
	}

	public String getCurrency() {
		return currency;
	}

	public String getTariff() {
		return tariff;
	}

	public float getBaseRate() {
		return baseRate;
	}

	public float getTotalFreight() {
		return totalFreight;
	}

	public float getQuantity() {
		return quantity;
	}

	public float getGrossWeightMT() {
		return grossWeightMT;
	}

	public float getTotalSurcharge() {
		return totalSurcharge;
	}

	public LocalDate getValidFrom() {
		return validFrom;
	}

	public LocalDate getValidTo() {
		return validTo;
	}

	public String getMode() {
		return mode;
	}

	public String getRateNoteNo() {
		return rateNoteNo;
	}

	public String getDescription() {
		return description;
	}

	public String getSoc() {
		return soc;
	}

	public String getNor() {
		return nor;
	}

	public String getEquipmentType() {
		return equipmentType;
	}

	public float getOogLength() {
		return oogLength;
	}

	public float getOogWidth() {
		return oogWidth;
	}

	public float getOogHeight() {
		return oogHeight;
	}

	public float getOogAfter() {
		return oogAfter;
	}

	public float getOogForward() {
		return oogForward;
	}

	public float getOogRight() {
		return oogRight;
	}

	public float getOogLeft() {
		return oogLeft;
	}

	public float getOogTop() {
		return oogTop;
	}

	public float getOogWeight() {
		return oogWeight;
	}

	public String getOogEquipment() {
		return oogEquipment;
	}

	public float getOogSlotLoss() {
		return oogSlotLoss;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public void setAmendmentNo(String amendmentNo) {
		this.amendmentNo = amendmentNo;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public void setDelivery(String delivery) {
		this.delivery = delivery;
	}

	public void setClassName(String className) {
		this.className = className;
	}

	public void setTos(String tos) {
		this.tos = tos;
	}

	public void setTransportSvc(String transportSvc) {
		this.transportSvc = transportSvc;
	}

	public void setOfferAllIn(String offerAllIn) {
		this.offerAllIn = offerAllIn;
	}

	public void setAmount(float amount) {
		this.amount = amount;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public void setTariff(String tariff) {
		this.tariff = tariff;
	}

	public void setBaseRate(float baseRate) {
		this.baseRate = baseRate;
	}

	public void setTotalFreight(float totalFreight) {
		this.totalFreight = totalFreight;
	}

	public void setQuantity(float quantity) {
		this.quantity = quantity;
	}

	public void setGrossWeightMT(float grossWeightMT) {
		this.grossWeightMT = grossWeightMT;
	}

	public void setTotalSurcharge(float totalSurcharge) {
		this.totalSurcharge = totalSurcharge;
	}

	public void setValidFrom(LocalDate validFrom) {
		this.validFrom = validFrom;
	}

	public void setValidTo(LocalDate validTo) {
		this.validTo = validTo;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public void setRateNoteNo(String rateNoteNo) {
		this.rateNoteNo = rateNoteNo;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setSoc(String soc) {
		this.soc = soc;
	}

	public void setNor(String nor) {
		this.nor = nor;
	}

	public void setEquipmentType(String equipmentType) {
		this.equipmentType = equipmentType;
	}

	public void setOogLength(float oogLength) {
		this.oogLength = oogLength;
	}

	public void setOogWidth(float oogWidth) {
		this.oogWidth = oogWidth;
	}

	public void setOogHeight(float oogHeight) {
		this.oogHeight = oogHeight;
	}

	public void setOogAfter(float oogAfter) {
		this.oogAfter = oogAfter;
	}

	public void setOogForward(float oogForward) {
		this.oogForward = oogForward;
	}

	public void setOogRight(float oogRight) {
		this.oogRight = oogRight;
	}

	public void setOogLeft(float oogLeft) {
		this.oogLeft = oogLeft;
	}

	public void setOogTop(float oogTop) {
		this.oogTop = oogTop;
	}

	public void setOogWeight(float oogWeight) {
		this.oogWeight = oogWeight;
	}

	public void setOogEquipment(String oogEquipment) {
		this.oogEquipment = oogEquipment;
	}

	public void setOogSlotLoss(float oogSlotLoss) {
		this.oogSlotLoss = oogSlotLoss;
	}

}
