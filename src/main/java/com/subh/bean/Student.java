package com.subh.bean;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;


@Component("learner") //converts pojo class to spring bean class
@Lazy(true)
public class Student {

	public Student() {
		
		System.out.println("Student class object created");
	}
	
	
}
