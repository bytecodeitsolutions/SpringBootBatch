package com.bytecode.beans.impl;

import org.springframework.stereotype.Component;

import com.bytecode.beans.Payment;

@Component
public class DebitCard implements Payment{

	@Override
	public String pay(double amt) {
		return "payment done using debit card of rs"+amt;
	}

}
