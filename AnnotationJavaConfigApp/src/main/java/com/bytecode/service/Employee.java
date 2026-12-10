package com.bytecode.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.bytecode.beans.Payment;

@Component
public class Employee {

	@Value("${emp.id}")
	private int empId;

	@Value("${emp.name}")
	private String empName;

	@Value("${emp.amt}")
	private double amount;

	@Autowired
	private Payment payment;

	public Employee() {
		System.out.println("Employee class 0 param constructor");
	}

	public String getPayment() {

		return "Employee name =" + empId + " empName =" + empName + "   " + payment.pay(amount);
	}
}
