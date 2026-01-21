package com.hobartgram.controller;

import com.hobartgram.dto.*;
import com.hobartgram.entity.UploadedFile;
import com.hobartgram.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.hobartgram.service.UserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping("/login")
	public ResponseEntity<CustomResponse<Void>> login(@Valid @RequestBody LoginRequest loginRequest, BindingResult result, HttpServletRequest request) {
		userService.loginUser(loginRequest, result, request);
		return ResponseEntity.ok(CustomResponse.successMessage("Login successful, welcome " + loginRequest.getUsername()));
	}

	@PostMapping("/register")
	public ResponseEntity<CustomResponse<Void>> register(@Valid @RequestBody RegisterRequest registerRequest, BindingResult result) {
		userService.registerUser(registerRequest, result);
		return ResponseEntity.ok(CustomResponse.successMessage("Registered user " + registerRequest.getUsername() + " successfully"));
	}

	@GetMapping("/users")
	public ResponseEntity<CustomResponse<Page<User>>> getAllUsers(@PageableDefault(size = 15) Pageable pageable) {
		return ResponseEntity.ok(CustomResponse.successOf(userService.getAllUsers(pageable), "Fetched users successfully"));
	}

	@GetMapping("/users/{id}")
	public ResponseEntity<CustomResponse<User>> getUserById(@PathVariable Integer id) {
		User user = userService.findUserById(id);
		return ResponseEntity.ok(CustomResponse.successOf(user, "Fetched user " + user.getUsername()));
	}

	@PatchMapping("/users/{id}")
	public ResponseEntity<CustomResponse<User>> updateUser(@Valid @PathVariable Integer id, @RequestBody PatchUserRequest request, BindingResult result) {
		User user = userService.updateUserById(id, request, result);
		return ResponseEntity.ok(CustomResponse.successOf(user, "Updated user " + user.getUsername()));
	}

	@DeleteMapping("/users")
	public ResponseEntity<CustomResponse<Void>> deleteUser(HttpServletRequest request) {
		userService.deleteUser(request);
		return ResponseEntity.ok(CustomResponse.successMessage("User deleted and logged out successfully"));
	}

	@GetMapping("/me")
	public ResponseEntity<CustomResponse<User>> me() {
		User user = userService.getCurrentAuthenticatedUser();
		return ResponseEntity.ok(CustomResponse.successOf(user, "Fetched user " + user.getUsername()));
	}

	@PostMapping("/user/profile-image")
	public ResponseEntity<CustomResponse<Void>> uploadAndSetProfileImage(@RequestParam("file") MultipartFile file) {
		return ResponseEntity.ok(CustomResponse.successMessage("Profile picture set successfully, url: " + userService.uploadAndSetProfileImage(file)));
	}

	@GetMapping("/users/all-uploaded-files")
	public ResponseEntity<CustomResponse<Page<UploadedFile>>> getAllUploadedFiles(@PageableDefault(size = 15) Pageable pageable) {
		return ResponseEntity.ok(CustomResponse
			.successOf(userService.getAllUploadedFiles(pageable), "All uploaded files fetched successfully"));
	}

	@PatchMapping("/user/update-profile-image")
	public ResponseEntity<CustomResponse<Void>> updateProfileImageWithUrl(@RequestBody ImageUrlDto imageUrlDto) {
		userService.updateProfileImage(imageUrlDto.getImageUrl());
		return ResponseEntity.ok(CustomResponse.successMessage("Profile picture updated successfully, url: " + imageUrlDto.getImageUrl()));
	}

	@DeleteMapping("/user/profile-image")
	public ResponseEntity<CustomResponse<Void>> deleteProfileImage() {
		userService.deleteProfileImage();
		return ResponseEntity.ok(CustomResponse.successMessage("Profile picture deleted successfully"));
	}
}
