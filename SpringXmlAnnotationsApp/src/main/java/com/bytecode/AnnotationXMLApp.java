package com.bytecode;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.bytecode.beans.InterService;
import com.bytecode.beans.Test1;

public class AnnotationXMLApp {

	public static void main(String[] args) {

		//ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		InterService interService=context.getBean("interService",InterService.class);
		interService.service();
		((AbstractApplicationContext) context).close();
	}

}
