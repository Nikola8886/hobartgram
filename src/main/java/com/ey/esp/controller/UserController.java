package com.ey.esp.controller;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.esp.dto.LoginRequest;
import com.ey.esp.dto.RegisterRequest;
import com.ey.esp.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class UserController {
	
	private final UserService userService;	

	@Autowired
	public UserController(UserService userService) {		
		this.userService = userService;
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@Valid @RequestBody LoginRequest loginRequest, BindingResult result, HttpServletRequest request) {
		if (result.hasErrors()) {
            String errors = result.getAllErrors().stream()
                .map(ObjectError::getDefaultMessage)
                .collect(Collectors.joining("; "));
            return ResponseEntity.status(400).body(errors);
        }

        if (this.userService.loginUser(loginRequest, request))
            return ResponseEntity.ok("Login successful");
        else
            return ResponseEntity.status(401).body("Invalid credentials");        
	}
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest request, BindingResult result) {
		if (result.hasErrors()) {
			String errors = result.getAllErrors().stream()
			        .map(ObjectError::getDefaultMessage)
			        .collect(Collectors.joining("; "));

			    return ResponseEntity.status(400).body(errors);
		}
		
		if(userService.registerUser(request)) 
			return ResponseEntity.ok("Registered successfully");
		else 
			return ResponseEntity.status(409).body("User already exists");
	}
}
