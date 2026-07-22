package com.ap.dto;

public class Payment{
	
	private Integer id;
	private Double ammount;
	private String status;
	
	
	public Payment() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Payment(Integer id, Double ammount, String status) {
		super();
		this.id = id;
		this.ammount = ammount;
		this.status = status;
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
	@Override
	public String toString() {
		return "Payment [id=" + id + ", ammount=" + ammount + ", status=" + status + "]";
	}
	
	
	

}
