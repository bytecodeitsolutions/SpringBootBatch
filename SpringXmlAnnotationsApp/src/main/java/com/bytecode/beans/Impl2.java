package com.bytecode.beans;

import org.springframework.stereotype.Component;

@Component
public class Impl2 implements Inter1{

	@Override
	public void i1() {
		System.out.println("Impl2 i1 method");
		
	}

}
