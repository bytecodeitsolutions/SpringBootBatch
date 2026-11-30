package com.bytecode.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class InterService {
    
	@Autowired
	//@Qualifier("impl2")
	private Inter1 inter1;

	public void service() {
		inter1.i1();
	}
}
