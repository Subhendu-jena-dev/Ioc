package com.subh.dependencyinjection;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy(true)
public class Engine {
	{
		System.out.println("Engine object created");
		
	}
	
	void start() {
		System.out.println("Engine starts");
	}
}
