package com.ey.esp.controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ey.esp.dto.LoginRequest;
import com.ey.esp.dto.RegisterRequest;
import com.ey.esp.entity.User;
import com.ey.esp.service.UserService;

import jakarta.validation.Valid;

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
	public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request, BindingResult result) {
		if (result.hasErrors()) {
			List<String> errors = result.getAllErrors().stream()
	                .map(ObjectError::getDefaultMessage)
	                .collect(Collectors.toList());
			return ResponseEntity.badRequest().body(errors);
		}
		
		return userService.registerUser(request);
	}
	
	@PostMapping("/log_out")
	public ResponseEntity<String> logout() {
		return userService.logoutUser();
	}
}
