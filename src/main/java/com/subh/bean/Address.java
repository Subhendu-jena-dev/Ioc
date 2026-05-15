package com.subh.bean;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component //converts this pojoclass to spring bean class
@Lazy(true)//it stop the ioc container to create object of this class untill we are not
           //using object of this class
public class Address {
	
	public Address() {
		
		System.out.println("Address object created");
	}
	
	
}
