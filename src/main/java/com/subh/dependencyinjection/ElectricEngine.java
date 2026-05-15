package com.subh.dependencyinjection;

import org.springframework.stereotype.Component;

@Component("ee")
public class ElectricEngine implements TrainEngine {
	
    @Override
   public void running() {
	System.out.println("Electric Wp7 engine running");
     }

 
}
