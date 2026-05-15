package com.subh.bean;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class Appinfo {
	@Value("${app.name}")
	String appName;
	@Value("${app.team}")
	String developmentTeam;
	@Value("${app.version}")  //Expresion language spring
	float appVersion;
	
	
	@PostConstruct
	void inIt() {
		if (appName!=null && developmentTeam!=null && appVersion!=0.0) {
			System.out.println("All data initialised");
		}
		else {
			System.out.println("app info object is not created");
		}
	}
	
	
	@PreDestroy
	void destroy() {
		appName=null;
		appVersion=0.0f;
		developmentTeam=null;
		System.out.println("Object destroyed");
		
	}
	
	
	@Override
	public String toString() {
		return "Appinfo [appName=" + appName+ ", developmentTeam=" + developmentTeam + ", appVersion="
				+ appVersion + "]";
	}
}
