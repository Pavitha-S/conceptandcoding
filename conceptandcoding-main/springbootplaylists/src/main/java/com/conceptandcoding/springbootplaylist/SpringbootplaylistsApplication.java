package com.conceptandcoding.springbootplaylist;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import com.conceptandcoding.springbootplaylist.video5.LifeCycleOfBean;

@SpringBootApplication
//@ComponentScan(basePackages="com.conceptandcoding.springbootplaylist.video5")
public class SpringbootplaylistsApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context=SpringApplication.run(SpringbootplaylistsApplication.class, args);
		
	//	LifeCycleOfBean life=new LifeCycleOfBean();
	//	life.process();    // it is throwing the null pointer exception as BeanLifeCycle is not getted the initialization
		
		 LifeCycleOfBean life = context.getBean(LifeCycleOfBean.class);
		    life.process();
	}

}
