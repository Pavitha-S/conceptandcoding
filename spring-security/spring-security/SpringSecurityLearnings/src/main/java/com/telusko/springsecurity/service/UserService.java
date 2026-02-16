package com.telusko.springsecurity.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.telusko.springsecurity.model.Users;
import com.telusko.springsecurity.repo.UserRepo;

@Service
public class UserService {
	
	@Autowired
	UserRepo repo;
	
	
	private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);
	
	public Users register(Users user)
	{
		user.setPassword(encoder.encode(user.getPassword()));
		repo.save(user);
		return user;
	}

}
