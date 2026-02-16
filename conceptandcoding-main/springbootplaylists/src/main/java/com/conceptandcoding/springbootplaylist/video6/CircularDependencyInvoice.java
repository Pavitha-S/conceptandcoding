package com.conceptandcoding.springbootplaylist.video6;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CircularDependencyInvoice {
	
	@Autowired
	CircularDependencyOrder order;

}
