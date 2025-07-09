package com.ey.esp.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ey.esp.dto.LoginRequest;
import com.ey.esp.dto.RegisterRequest;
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
	public ResponseEntity<String> registerUser(RegisterRequest registerRequest) {
		// checkIfUserExists();
		Optional<User> optionalUser = userRepository.findByUsername(registerRequest.getUsername());
		
		if(optionalUser.isPresent())			        
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User already exists");	
		
		// to-do : validate 		
		
		ModelMapper modelMapper = new ModelMapper();
		User user = modelMapper.map(registerRequest, User.class);		
		user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
	    userRepository.save(user);
	    return ResponseEntity.ok("Registered successfully");
	}

	@Override
	public ResponseEntity<String> logoutUser() {
		return ResponseEntity.ok("Logged out successfully");
	}
}
