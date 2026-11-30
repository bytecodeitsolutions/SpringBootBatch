package com.bytecode.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Scope("singleton")
@Component
public class Test1 {
	
	@Value("101")
	private int a;
	@Value("java")
	private String b;
	
	//@Autowired
	private Test2 test2;

	public Test1() {
		System.out.println("Test1 class 0 param constructor");
	}

	//@Autowired
	public Test1(Test2 test2) {
		System.out.println("Test1 class 1 param constructor");
		this.test2 = test2;
	}

	@Autowired
	public void setTest2(Test2 test2) {
		System.out.println("Test1 class 1 param setter method");
		this.test2 = test2;
	}

	public void m1() {
		System.out.println(a +" "+b);
		test2.m2();
	}
}
