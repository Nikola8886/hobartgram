package com.ey.esp.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ey.esp.dto.LoginRequest;
import com.ey.esp.entity.User;
import com.ey.esp.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	@Autowired
	public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}	
	
	
	@Override
	public ResponseEntity<String> logInUser(LoginRequest loginRequest) {
		Optional<User> optionalUser = userRepository.findByUsername(loginRequest.getUsername());
		
		if(optionalUser.isPresent()) {
			User user = optionalUser.get();
	        if (passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) 
	            return ResponseEntity.ok("Login successful");				
		}			
		
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");		
	}

	@Override
	public User saveUser(User user) {
		return userRepository.save(user);
	}
}
