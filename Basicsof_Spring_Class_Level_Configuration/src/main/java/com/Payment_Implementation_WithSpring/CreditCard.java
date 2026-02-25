package com.Payment_Implementation_WithSpring;

import org.springframework.stereotype.Component;

@Component
public class CreditCard implements Payment{
	public void send() {
		System.out.println("Payment through Credit Card");
	}
}
