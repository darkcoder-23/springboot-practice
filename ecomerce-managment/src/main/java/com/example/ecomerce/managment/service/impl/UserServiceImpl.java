package com.example.ecomerce.managment.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.ecomerce.managment.Model.User;
import com.example.ecomerce.managment.Repositry.UserRepository;
import com.example.ecomerce.managment.service.UserService;

@Service
public class UserServiceImpl implements UserService, UserDetailsService{
	
	@Autowired
	private UserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = userRepository.findByUsername(username); 
		if(user == null) {
			System.out.println("User not found");
		}
		return new UserDetailsImpl(user);
	}
	
	
}
