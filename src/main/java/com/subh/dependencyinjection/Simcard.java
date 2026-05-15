package com.subh.dependencyinjection;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy(true)
public class Simcard {
	
	@Value("8260835768")
    long number;
}
