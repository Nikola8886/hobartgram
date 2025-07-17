package com.ey.esp.controller;

import java.util.stream.Collectors;

import com.ey.esp.dto.PatchUserRequest;
import com.ey.esp.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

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
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
		}

		if (this.userService.loginUser(loginRequest, request))
			return ResponseEntity.ok("Login successful, welcome " +  loginRequest.getUsername());
		else
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
	}

	@PostMapping("/register")
	public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest request, BindingResult result) {
		if (result.hasErrors()) {
			String errors = result.getAllErrors().stream()
				.map(ObjectError::getDefaultMessage)
				.collect(Collectors.joining("; "));

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
		}

		if (userService.registerUser(request))
			return ResponseEntity.ok("Registered successfully");
		else
			return ResponseEntity.status(HttpStatus.CONFLICT).body("User already exists");
	}

	@GetMapping("/users")
	public ResponseEntity<Page<User>> getAllUsers(@PageableDefault(size = 15) Pageable pageable) {
		return ResponseEntity.ok(userService.getAllUsers(pageable));
	}

	@GetMapping("/users/{id}")
	public ResponseEntity<String> getUserById(@PathVariable Integer id) {
		return userService.findUserById(id).map(user -> ResponseEntity.ok(user.toString()))
			.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found"));
	}

	@PatchMapping("/users/{id}")
	public ResponseEntity<String> patchUser(@Valid @PathVariable Integer id, @RequestBody PatchUserRequest request, BindingResult result) {
		if (result.hasErrors()) {
			String errors = result.getAllErrors().stream()
				.map(ObjectError::getDefaultMessage)
				.collect(Collectors.joining("; "));

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
		}

		return userService.patchUserById(id, request).map(user -> ResponseEntity.ok("Updated user successfully: " + user))
			.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("User could not be updated"));
	}

	@DeleteMapping("/users")
	public ResponseEntity<String> deleteUser(HttpServletRequest request) {
		if (userService.deleteUser(request))
			return ResponseEntity.ok("User deleted and logged out successfully");
		else
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User could not be deleted");
	}
}
