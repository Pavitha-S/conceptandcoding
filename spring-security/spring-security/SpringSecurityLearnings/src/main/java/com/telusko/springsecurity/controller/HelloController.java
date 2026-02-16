package com.telusko.springsecurity.controller;

import java.net.http.HttpRequest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController 
public class HelloController {
	
	@GetMapping("/")
	public String greet(HttpServletRequest request)
	{
		return "Welcome Telusko"+request.getSession().getId();
	}

}
