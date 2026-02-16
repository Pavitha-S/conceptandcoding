package com.conceptandcoding.springbootplaylist.video5;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Lazy
@Component
public class BeanLifeCycle {
	
	BeanLifeCycle()
	{
		System.out.println("*Getting the bean of BeanLifeCycle");
		
	}
	
	@PostConstruct
	public void initialize()
	{
		System.out.println("*Bean life cycle object is created and dependency are injected");
		
	}
	
	public void process()
	{
		System.out.println("Process method in BeanLifeCycle");
	}

}
