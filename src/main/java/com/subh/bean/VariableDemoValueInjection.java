package com.subh.bean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy(true)
public class VariableDemoValueInjection {
	@Value("10")
	int i;
	
	@Value("2.5")
	float f;
	
	@Value("Q spiders")
	String s;

	@Override
	public String toString() {
		return "VariableDemoValueInjection [i=" + i + ", f=" + f + ", s=" + s + "]";
	}
	
	
	

}
