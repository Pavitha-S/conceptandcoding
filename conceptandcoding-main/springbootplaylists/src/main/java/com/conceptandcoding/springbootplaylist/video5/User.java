package com.conceptandcoding.springbootplaylist.video5;

public class User {
	
	String username;
	String useremail;
	
	User(String username,String useremail)
	{
		System.out.println("Using @configuration we have created the User object");
		
		this.username=username;
		this.useremail=useremail;
		
	}

}
