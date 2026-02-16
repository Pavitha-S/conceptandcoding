package com.conceptandcoding.springbootplaylist.video5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

// Bean and its life cycle


@Component
public class Video5 {
	
	
	String name;
	int id;
	
	Video5()
	{
		System.out.println("Using @Component for this bean creation");
		
		// while mentioning that this class as the component 
		// we have keep one default constructor for the spring to create the object for this class
		// else it will through the error 
	}
	
	Video5(String name, int id)
	{
		this.name=name;
		this.id=id;
	}

}
