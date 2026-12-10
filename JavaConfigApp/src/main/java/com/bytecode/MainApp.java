package com.bytecode;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.bytecode.beans.Test;
import com.bytecode.beans.Test1;
import com.bytecode.config.ApplicationConfig;

public class MainApp {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
		Test t1 = context.getBean("m1", Test.class);
		Test1 t2 = context.getBean("m2", Test1.class);

	}

}
