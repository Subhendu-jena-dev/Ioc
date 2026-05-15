package com.subh.dependencyinjection;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy(true)
public class Person {
	@Value("Subh")
	String name;
	@Value("23")
	int age;
	
	AadhaarCard adharcard;
	//in constructor dependency @AutoWaired not required.
	// it gets the object from internal cache as it is stored there.
	public Person(AadhaarCard adharcard) {
		super();
		this.adharcard = adharcard;
		System.out.println("Adhar object created");
	}
	
	public void details() {
		System.out.println(name +" "+ age+" "+adharcard.id+" "+adharcard.address);
	}
	
	
}
