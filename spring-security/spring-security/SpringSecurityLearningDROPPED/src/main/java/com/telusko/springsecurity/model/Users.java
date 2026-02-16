package com.telusko.springsecurity.model;

import jakarta.persistence.Id;
import jakarta.persistence.Entity;


@Entity
public class Users {
	@Id
	private int id;
	private String user;
	private String password;

}
