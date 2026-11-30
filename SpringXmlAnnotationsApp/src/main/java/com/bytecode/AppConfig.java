package com.bytecode;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("com.bytecode")
@PropertySource("classpath:app.properties")
public class AppConfig {
   
}
