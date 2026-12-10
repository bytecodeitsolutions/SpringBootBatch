package com.bytecode.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.bytecode.beans.Test;
import com.bytecode.beans.Test1;

@Configuration
@ComponentScan("com.bytecode")
public class ApplicationConfig {

	@Bean
	public Test m1() {
		return new Test();
	}

	@Bean
	public Test1 m2() {
		return new Test1();
	}
}
