package com.ey.esp.controller;

import java.util.stream.Collectors;

import com.ey.esp.dto.CustomResponse;
import com.ey.esp.dto.PatchUserRequest;
import com.ey.esp.entity.User;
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

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping("/login")
	public ResponseEntity<CustomResponse<Void>> login(@Valid @RequestBody LoginRequest loginRequest, BindingResult result, HttpServletRequest request) {
		if (result.hasErrors()) {
			String errors = result.getAllErrors().stream()
				.map(ObjectError::getDefaultMessage)
				.collect(Collectors.joining("; "));
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(CustomResponse.errorOf(errors, HttpStatus.BAD_REQUEST));
		}

		userService.loginUser(loginRequest, request);
		return ResponseEntity.ok(CustomResponse.successMessage("Login successful, welcome " + loginRequest.getUsername()));
	}

	@PostMapping("/register")
	public ResponseEntity<CustomResponse<Void>> register(@Valid @RequestBody RegisterRequest registerRequest, BindingResult result) {
		if (result.hasErrors()) {
			String errors = result.getAllErrors().stream()
				.map(ObjectError::getDefaultMessage)
				.collect(Collectors.joining("; "));

			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(CustomResponse.errorOf(errors, HttpStatus.BAD_REQUEST));
		}

		userService.registerUser(registerRequest);
		return ResponseEntity.ok(CustomResponse.successMessage("Registered user " + registerRequest.getUsername() + " successfully"));
	}

	@GetMapping("/users")
	public ResponseEntity<CustomResponse<Page<User>>> getAllUsers(@PageableDefault(size = 15) Pageable pageable) {
		return ResponseEntity.ok(CustomResponse.successOf(userService.getAllUsers(pageable), "Fetched users successfully"));
	}

	@GetMapping("/users/{id}")
	public ResponseEntity<CustomResponse<Void>> getUserById(@PathVariable Integer id) {
		return userService.findUserById(id)
			.map(user -> ResponseEntity.ok(CustomResponse.successMessage(user.toString())))
			.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(CustomResponse.errorOf("User not found", HttpStatus.NOT_FOUND)));
	}

	@PatchMapping("/users/{id}")
	public ResponseEntity<CustomResponse<Void>> patchUser(@Valid @PathVariable Integer id, @RequestBody PatchUserRequest request, BindingResult result) {
		if (result.hasErrors()) {
			String errors = result.getAllErrors().stream()
				.map(ObjectError::getDefaultMessage)
				.collect(Collectors.joining("; "));

			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(CustomResponse.errorOf(errors, HttpStatus.BAD_REQUEST));
		}

		return userService.patchUserById(id, request)
			.map(user -> ResponseEntity.ok(CustomResponse.successMessage("Updated user " + user.getUsername())))
			.orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body(CustomResponse.errorOf("User could not be updated", HttpStatus.NOT_FOUND)));
	}

	@DeleteMapping("/users")
	public ResponseEntity<CustomResponse<Void>> deleteUser(HttpServletRequest request) {
		userService.deleteUser(request);
		return ResponseEntity.ok(CustomResponse.successMessage("User deleted and logged out successfully"));
	}
}
