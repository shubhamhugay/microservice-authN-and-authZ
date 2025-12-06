package com.wee4u.auth.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.wee4u.auth.entity.Users;
import com.wee4u.auth.repository.UserRepository;

@Service
public class UserService {
	
	UserRepository userRepository;

	public UserService(UserRepository userRepository) 
	{
    this.userRepository = userRepository;		
	}
	
	
	
	public Users createUser(Users user) 
	{
		if(user!=null) {
			System.out.println("user has been created ");
			return  userRepository.save(user);

		}
		else {
			System.out.println("user is null");
			return  null;
		}
		
	}
	
	
	public List<Users> getAllUser() 
	{
		return userRepository.findAll();
	}
	
	
	
}

