package com.Payment_Implementation_WithSpring;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class UPI implements Payment {
	public void send() {
		System.out.println("Payment through UPI");
	}

}
