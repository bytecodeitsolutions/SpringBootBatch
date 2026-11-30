package com.bytecode;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.bytecode.service.ServiceDemo;

public class MainApp {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		ServiceDemo obj = context.getBean("serviceDemo", ServiceDemo.class);
		obj.getService();
	}

}
