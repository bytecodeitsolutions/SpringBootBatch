package com.bytecode.beans.impl;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.bytecode.beans.Payment;

@Component
@Primary
public class UPI implements Payment {

	@Override
	public String pay(double amt) {
		return "payment done using  UPI of rs"+amt;
	}

}
