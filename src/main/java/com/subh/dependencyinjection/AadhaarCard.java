package com.subh.dependencyinjection;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy(true)
public class AadhaarCard {

	@Value("503258066016")
	String id;
	@Value("Bhubaneswar")
	String address;
}
