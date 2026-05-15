package com.subh.dependencyinjection;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("ce")
@Primary
public class CoalEnging implements TrainEngine {

	@Override
	public void running() {
		System.out.println("Coal engine Stephen is running");

	}

}
