package com.bytecode.beans.impl;

import org.springframework.stereotype.Component;

import com.bytecode.beans.Payment;

@Component
public class CreditCard implements Payment{

	@Override
	public String pay(double amt) {
		return "payment done using credit card of rs"+amt;
	}

}
