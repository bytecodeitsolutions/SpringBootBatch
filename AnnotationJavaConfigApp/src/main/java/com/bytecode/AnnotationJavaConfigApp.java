package com.bytecode;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

import com.bytecode.config.ApplicationConfig;
import com.bytecode.service.Employee;

public class AnnotationJavaConfigApp {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
		Employee employee = context.getBean("employee", Employee.class);
		System.out.println(employee.getPayment());
		((AbstractApplicationContext) context).close();
	}

}
