package com.BankingApplication.dto;

public class TransferDto {
	
	private Long senderAccountNum;
	private Long recieverAccountNum;
	private Double amount;
	
	public Long getSenderAccountNum() {
		return senderAccountNum;
	}
	public void setSenderAccountNum(Long senderAccountNum) {
		this.senderAccountNum = senderAccountNum;
	}
	public Long getRecieverAccountNum() {
		return recieverAccountNum;
	}
	public void setRecieverAccountNum(Long recieverAccountNum) {
		this.recieverAccountNum = recieverAccountNum;
	}
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	
	

}
