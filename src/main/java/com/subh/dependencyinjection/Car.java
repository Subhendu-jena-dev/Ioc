package com.subh.dependencyinjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy(true)
public class Car {
	
	@Autowired
	 private Engine engine;
	
	{
		System.out.println("car object created");
	}
	
	
	public void run() {
		engine.start();
	}
}
