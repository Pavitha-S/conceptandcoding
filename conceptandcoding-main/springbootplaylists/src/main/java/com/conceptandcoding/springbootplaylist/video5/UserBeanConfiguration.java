package com.conceptandcoding.springbootplaylist.video5;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;

@Configuration
public class UserBeanConfiguration {
	
	UserBeanConfiguration()
	{
		System.out.println("Just checking that it is creating the bean for the configuration annotation");
	}
	
	@Lazy
	@Bean
	public User createUserObject()
	{
		return new User("DefaultUsername","DefaultPassword");
	}
	
	@Bean
	public User createOneMoreUserObject()
	{
		return new User("OneMoreUser","DefaultpasswordForthat");
	}
	

}
