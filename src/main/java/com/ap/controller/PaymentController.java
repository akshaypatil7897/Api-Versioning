package com.ap.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ap.dto.Payment;
import com.ap.dto.PaymentType;
import com.ap.dto.Paymentv1;

@RestController
@RequestMapping(value = "/payment")
public class PaymentController {

//	@GetMapping(value = "/{version}/get",version = "1")  ---- with url
	@GetMapping(version = "1")
	public Payment getPayment() {

		Payment payment = new Payment(101, 1000.0, "Pending");
		return payment;

	}
	
	@GetMapping(version = "2")
	public Paymentv1 getPaymentv1() {

		Paymentv1 paymentv1=new Paymentv1(101, 200.30, "PAID", new PaymentType("UPI", "GPAY"));
		return paymentv1;

	}

}
