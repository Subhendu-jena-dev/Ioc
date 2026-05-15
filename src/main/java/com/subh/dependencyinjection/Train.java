package com.subh.dependencyinjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Train {
     @Autowired
     @Qualifier("ee")
	TrainEngine engine;
     
     public void greenSignal() {
    	 engine.running();
     }
	
}
