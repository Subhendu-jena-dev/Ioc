package com.subh.dependencyinjection;

import org.springframework.stereotype.Component;

@Component("de")
public class DeiselEngine implements TrainEngine {

	@Override
	public void running() {
		System.out.println(" Deisel Engine WDG 4 running");
	}

}
