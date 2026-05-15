package com.subh.dependencyinjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy(true)
public class Mobile {
	private Simcard simcard;

	@Autowired
	public void setSimcard(Simcard simcard) {
		this.simcard = simcard;
		System.out.println("Sim card object created");
	}
	
	public void call() {
		System.out.println("made a call by sim card"+simcard.number);
	}
	
	
	

}
