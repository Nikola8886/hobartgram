package com.ey.esp.service;

import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.ey.esp.dto.LoginRequest;
import com.ey.esp.entity.User;

public interface UserService {
	
	public ResponseEntity<String> logInUser(LoginRequest loginRequest);
	public User saveUser(User user);
}
