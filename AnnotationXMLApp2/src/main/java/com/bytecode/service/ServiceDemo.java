package com.bytecode.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.bytecode.beans.I1;

@Component
public class ServiceDemo {

	
	private I1 i1;

	public void getService() {
		i1.m1();
	}

	public ServiceDemo() {
		System.out.println("ServiceDemo class 0 param constructor");
	}

	
	public void setI1(I1 i1) {
		this.i1 = i1;
	}

	@Autowired
	public ServiceDemo(I1 i1) {
		this.i1 = i1;
	}
}
