package com.ey.esp.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ey.esp.dto.LoginRequest;
import com.ey.esp.dto.RegisterRequest;
import com.ey.esp.entity.User;
import com.ey.esp.service.UserService;

@RestController
public class UserController {
	
	private final UserService userService;

	@Autowired
	public UserController(UserService userService) {		
		this.userService = userService;
	}
	
	
	@PostMapping("/log_in")
	public ResponseEntity<String> login(@RequestBody LoginRequest request) {
		return userService.logInUser(request);
	}
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
		return userService.registerUser(request);
	}
}
