package com.ap.dto;

public class Paymentv1 {
	
	private Integer id;
	private Double ammount;
	private String status;
	private PaymentType paymentType;
	
	
	
	public Paymentv1() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Paymentv1(Integer id, Double ammount, String status, PaymentType paymentType) {
		super();
		this.id = id;
		this.ammount = ammount;
		this.status = status;
		this.paymentType = paymentType;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Double getAmmount() {
		return ammount;
	}
	public void setAmmount(Double ammount) {
		this.ammount = ammount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public PaymentType getPaymentType() {
		return paymentType;
	}
	public void setPaymentType(PaymentType paymentType) {
		this.paymentType = paymentType;
	}
	
	@Override
	public String toString() {
		return "Paymentv1 [id=" + id + ", ammount=" + ammount + ", status=" + status + ", paymentType=" + paymentType
				+ "]";
	}
	
	
	
	

}
