package com.example.ecomerce.managment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecomerce.managment.Model.User;
import com.example.ecomerce.managment.Repositry.UserRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class UserController {

	@Autowired
	private UserRepository userRepository;
	
	@PostMapping("/register")
	public String registerUser(@RequestBody User user) {
		user.setPassword(user.getPassword());
		userRepository.save(user);
		return "User Registered Successfully";
	}
	
}
