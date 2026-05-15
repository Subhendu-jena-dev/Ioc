package com.subh.main;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.subh.config.FirstIOCConfig;
import com.subh.dependencyinjection.Car;
import com.subh.dependencyinjection.Mobile;
import com.subh.dependencyinjection.Person;
import com.subh.dependencyinjection.Train;
import com.subh.dependencyinjection.TrainEngine;

public class DependencyInjectionTest {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(FirstIOCConfig.class);
		//variable value injection
//	Car car=context.getBean(Car.class);
//	car.run();
		
		//setter value injection
		
//		Mobile mobile=context.getBean(Mobile.class);
//		mobile.call();
		
		//consturctor dependency injection
//	Person person=context.getBean(Person.class);
//	person.details();
		
		
	 //interface dependency Injection
		Train train=context.getBean(Train.class);
		train.greenSignal();
	 
		context.close();
	}
}
