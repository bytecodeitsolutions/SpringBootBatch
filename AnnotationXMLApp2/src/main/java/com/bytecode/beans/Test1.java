package com.bytecode.beans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("t1")
@Primary
public class Test1 implements I1{

	@Override
	public void m1() {
	System.out.println("Test1 m1");
		
	}
	
	public Test1() {
		System.out.println("Test1 class 0 param constructor");
	}

}
