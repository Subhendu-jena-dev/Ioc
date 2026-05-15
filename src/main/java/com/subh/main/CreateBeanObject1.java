package com.subh.main;

import java.util.ArrayList;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.subh.bean.Address;
import com.subh.bean.ConstructorDemovalueInjection;
import com.subh.bean.SetterDemoValueInjection;
import com.subh.bean.Student;
import com.subh.bean.VariableDemoValueInjection;
import com.subh.config.FirstIOCConfig;

public class CreateBeanObject1 {
	public static void main(String[] args) throws InterruptedException {
		//create application context(IOC) with configuration class
		ApplicationContext context=new AnnotationConfigApplicationContext(FirstIOCConfig.class);
		
		System.out.println("==============");
		
		//return type is Object so need to down cast to use the object ,getBean(String beanid);
		//default bean id is class name of class starting with small case.other wise we can give custome 
		//bean id by @component(custome bean id )
//		Student student=(Student)context.getBean("learner");
//		System.out.println(student);
//		
//		Thread.sleep(3000);
//		Address add=(Address)context.getBean("address");
//		System.out.println(add);
		
		//return type is component class no down casting needed ,getBean(classname.class)
		
//		Address address=context.getBean(Address.class);
//		System.out.println(address);
//		
//		ArrayList<Integer> list=(ArrayList<Integer>)context.getBean("intlist");
//		list.add(30);
//		System.out.println(list);
		
		
//		VariableDemoValueInjection v=(VariableDemoValueInjection)context.getBean("variableDemoValueInjection");
//		
//		System.out.println(v);
		
		
//		SetterDemoValueInjection s=context.getBean(SetterDemoValueInjection.class);
//		System.out.println(s);
		
		
		ConstructorDemovalueInjection c=context.getBean(ConstructorDemovalueInjection.class);
		System.out.println(c);
		
	}

}
