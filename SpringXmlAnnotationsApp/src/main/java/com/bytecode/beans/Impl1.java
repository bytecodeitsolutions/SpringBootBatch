package com.bytecode.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
@Primary
public class Impl1 implements Inter1{
	
	@Value("${app.a}")
	private int x;
	
	@Value("${app.b}")
	private String y;
	
	@PostConstruct
	public void start() {
		System.out.println("start");
	}
	
	@PreDestroy
	public void stop() {
		System.out.println("stop");
	}
	@Override
	public void i1() {
		System.out.println("Impl1 i1 method "+x +" "+y);
		
	}
}
