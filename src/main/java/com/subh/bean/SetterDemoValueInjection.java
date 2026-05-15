package com.subh.bean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy(true)
public class SetterDemoValueInjection {

	int i;
	float f;
	String s;
	
	
	@Value("15")
	public void setI(int i) {
		System.out.println("setter value injection executed");
		this.i = i;
	}
	
	
	@Value("10.3")
	public void setF(float f) {
		this.f = f;
	}
	
	@Value("j spider")

	public void setS(String s) {
		this.s = s;
	}
	
	@Override
	public String toString() {
		return "SetterDemoValueInjection [i=" + i + ", f=" + f + ", s=" + s + "]";
	}

	
	
}
