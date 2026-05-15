package com.subh.config;

import java.util.ArrayList;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages = "com.subh")//create object of bean class for com.subh or sub package.
@PropertySource("classpath:app.properties")
public class FirstIOCConfig {
	
	@Bean("intlist")
	@Lazy(true)
	public ArrayList<Integer> createIntegerArrayList(){
		System.out.println("Array list object created");
		
		return new ArrayList<Integer>();
		
	}
	
}
