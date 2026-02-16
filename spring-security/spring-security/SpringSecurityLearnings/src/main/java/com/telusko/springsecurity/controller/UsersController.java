package com.telusko.springsecurity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.telusko.springsecurity.model.Users;
import com.telusko.springsecurity.service.UserService;

@RestController
public class UsersController {
	
	@Autowired
	UserService userService;
	
	
	@PostMapping("/register")
	public Users register(@RequestBody Users user)
	{
		
		return userService.register(user);
	}
	
	//jwt
	
	@PostMapping("/login")
	public String login(@RequestBody Users user)
	{
		System.out.println(user);
		return "Success";
	}

}
