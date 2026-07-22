package com.ap.dto;

public class PaymentType {
	
	private String type;
	private String appName;
	
	
	public PaymentType() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PaymentType(String type, String appName) {
		super();
		this.type = type;
		this.appName = appName;
	}

	public String getType() {
		return type;
	}
	
	public void setType(String type) {
		this.type = type;
	}
	public String getAppName() {
		return appName;
	}
	public void setAppName(String appName) {
		this.appName = appName;
	}
	
	@Override
	public String toString() {
		return "PaymentType [type=" + type + ", appName=" + appName + "]";
	}
	

}
