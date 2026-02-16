package com.conceptandcoding.springbootplaylist.video6;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class CircularDependencyOrder {
	
	@Lazy
	@Autowired
	CircularDependencyInvoice invoice;
	

}
