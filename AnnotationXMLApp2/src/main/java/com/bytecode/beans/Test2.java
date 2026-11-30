package com.bytecode.beans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("t2")
@Primary
public class Test2 implements I1 {

	@Override
	public void m1() {
		System.out.println("Test2==m1");
		
	}
   public Test2() {
	   System.out.println("Test2 class 0 param constructor");
   }
}
