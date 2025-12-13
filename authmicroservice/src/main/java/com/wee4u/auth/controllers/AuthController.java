package com.wee4u.auth.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.wee4u.auth.entity.AuthRequest;
import com.wee4u.auth.entity.Users;
import com.wee4u.auth.util.JWTUtil;

@RestController
public class AuthController {

	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	
	JWTUtil jwtUtil;

	@PostMapping("/authenticate")
	public String generateToken(@RequestBody AuthRequest authRequest) {
		try {
			authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
			
		return	jwtUtil.generateToken(authRequest.getUsername());
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("error occured  " + e);
			e.printStackTrace();
		}
		return "error creating token";

	}
	

}
