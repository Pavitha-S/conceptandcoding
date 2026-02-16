package com.conceptandcoding.springbootplaylist.video5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class LifeCycleOfBean {
	
	@Autowired
	BeanLifeCycle bean;

	

	public LifeCycleOfBean()
	{
		System.out.println("*Bean of Life Cycle Of bean");
	}
	
	@PostConstruct
	public void initialize()
	{
		System.out.println("*in the class Life cycle of bean and the method of post construct");
		
	}
	
	@PreDestroy
	public void destroy()
	{
		System.out.println("*in the class Life cycle of bean and the method of pre destroy");
	}
	
	public void process()
	{
		bean.process();
		System.out.println("Process in Life Cycle of bean");
	
	}
	
	

}
