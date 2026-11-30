package com.bytecode.beans;

import org.springframework.stereotype.Component;

@Component("t3")
public class Test3 implements I1 {

	@Override
	public void m1() {
		System.out.println("Test3===m1");

	}

	public Test3() {
		System.out.println("Test3 class 0 param constructor");
	}

}
