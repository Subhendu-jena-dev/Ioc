package com.subh.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.subh.bean.Appinfo;
import com.subh.config.FirstIOCConfig;

public class InjectProprtiesMain {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context=
				new AnnotationConfigApplicationContext(FirstIOCConfig.class);
		Appinfo appinfo=context.getBean(Appinfo.class);
		System.out.println(appinfo);
		context.close();
	}
	
   
	
}
