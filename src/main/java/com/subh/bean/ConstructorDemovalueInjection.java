package com.subh.bean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy(true)
public class ConstructorDemovalueInjection {
	int i;
	float f;
	String s;
	
	
	public ConstructorDemovalueInjection(@Value("30") int i, @Value("10.5") float f,@Value("pyspider") String s) {
		super();
		System.out.println("Constructor value injection");
		this.i = i;
		this.f = f;
		this.s = s;
	}


	@Override
	public String toString() {
		return "ConstructorDemovalueInjection [i=" + i + ", f=" + f + ", s=" + s + "]";
	}
	
	
}
