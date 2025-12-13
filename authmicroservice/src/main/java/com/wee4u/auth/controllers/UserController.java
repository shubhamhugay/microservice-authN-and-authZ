package com.wee4u.auth.controllers;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wee4u.auth.entity.Users;
import com.wee4u.auth.service.UserService;

@RestController
@RequestMapping("/api/user")
public class UserController {

	
	UserService userService;
	public UserController(UserService userService) 
	{
		this.userService=userService;
	}
	
	
	@PostMapping("registeruser")
	public Users registerNewUser(@RequestBody Users user) 
	{
		return userService.createUser(user);
	}
	
	
	@GetMapping("getuser")
	public List<Users> getAllUser(){
		return userService.getAllUser();
	}
	
	
	
	@PreAuthorize("hasRole('USER')")
	@GetMapping("/normaluser")
	public String normalUser()
	{
		return "api for normal user";
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/adminuser")
	public String adminUser()
	{
		return "api for Admin user";
	}
	
	
	
	
}
