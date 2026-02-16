package com.telusko.springmvcboot;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
	
	@Before("execution(public String com.telusko.springmvcboot.HomeController.homeModel()")
	public void log()
	{
		System.out.println("From the Logging aspect class");
		System.out.println("getAliensMethod called");
		
	}

}
