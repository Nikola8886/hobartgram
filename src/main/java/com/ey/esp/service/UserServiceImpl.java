package com.ey.esp.service;

import com.ey.esp.dto.PatchUserRequest;
import com.ey.esp.dto.UserProfileDto;
import com.ey.esp.entity.UploadedFile;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Service;

import com.ey.esp.dto.LoginRequest;
import com.ey.esp.dto.RegisterRequest;
import com.ey.esp.entity.User;
import com.ey.esp.repository.UserRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.multipart.MultipartFile;

import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final AuthenticationManager authenticationManager;
	private final PasswordEncoder passwordEncoder;
	private final ModelMapper modelMapper;
	private final FileUploadService fileUploadService;

	@Autowired
	public UserServiceImpl(UserRepository userRepository, AuthenticationManager authenticationManager,
						   PasswordEncoder passwordEncoder, ModelMapper modelMapper, FileUploadService fileUploadService) {
		this.userRepository = userRepository;
		this.authenticationManager = authenticationManager;
		this.passwordEncoder = passwordEncoder;
		this.modelMapper = modelMapper;
		this.fileUploadService = fileUploadService;
	}

	@Override
	public void loginUser(LoginRequest loginRequest, BindingResult result, HttpServletRequest request) {
		checkForRequestBodyErrors(result);
		try {
			Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(
					loginRequest.getUsername(),
					loginRequest.getPassword()
				)
			);

			HttpSession oldSession = request.getSession(false);
			if (oldSession != null) {
				oldSession.invalidate();
			}
			HttpSession newSession = request.getSession(true);

			SecurityContextHolder.getContext().setAuthentication(authentication);

			newSession.setAttribute(
				HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
				SecurityContextHolder.getContext()
			);

		} catch (BadCredentialsException e) {
			throw new BadCredentialsException("Bad credentials");
		}
	}

	@Override
	public void registerUser(RegisterRequest registerRequest, BindingResult result) {
		checkForRequestBodyErrors(result);
		if (userRepository.findByUsername(registerRequest.getUsername()).isPresent())
			throw new IllegalStateException("Username is already taken");
		if (userRepository.findByEmail(registerRequest.getEmail()).isPresent())
			throw new IllegalStateException("Email is already taken");

		User user = modelMapper.map(registerRequest, User.class);
		user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
		userRepository.save(user);
	}

	@Override
	public Page<User> getAllUsers(Pageable pageable) {
		return userRepository.findAll(pageable);
	}

	@Override
	public User findUserById(Integer id) {
		return userRepository.findById(id)
			.orElseThrow(() -> new EntityNotFoundException("User not found"));
	}

	@Override
	public User updateUserById(Integer id, PatchUserRequest patchUserRequest, BindingResult result) {
		checkForRequestBodyErrors(result);
		User user = userRepository.findById(id)
			.orElseThrow(() -> new EntityNotFoundException("User not found"));

		if (!user.getUsername().equals(SecurityContextHolder.getContext().getAuthentication().getName()))
			throw new AccessDeniedException("You cannot change another user's profile");

		modelMapper.map(patchUserRequest, user);
		userRepository.save(user);
		return user;
	}

	@Override
	public void deleteUser(HttpServletRequest request) {
		userRepository.deleteById(getCurrentAuthenticatedUser().getId());
		HttpSession session = request.getSession(false);
		if (session != null) session.invalidate();

		SecurityContextHolder.clearContext();
	}

	@Override
	public User getUserByUsername(String username) {
		return userRepository.findByUsername(username)
			.orElseThrow(() -> new EntityNotFoundException("Could not find user " + username));
	}

	@Override
	public User getCurrentAuthenticatedUser() {
		return userRepository.findByUsername(SecurityContextHolder.getContext().getAuthentication().getName())
			.orElseThrow(() -> new IllegalStateException("Could not find current user, try logging in again"));
	}

	@Override
	public String uploadAndSetProfileImage(MultipartFile file) {
		User user = getCurrentAuthenticatedUser();
		String imageUrl = fileUploadService.uploadFile(file, user);
		user.setProfileImageUrl(imageUrl);
		userRepository.save(user);

		return imageUrl;
	}

	@Override
	public Page<UploadedFile> getAllUploadedFiles(Pageable pageable) {
		return fileUploadService.getUploadedFiles(pageable);
	}

	@Override
	public void updateProfileImage(String imageUrl) {
		User user = getCurrentAuthenticatedUser();
		fileUploadService.checkIfUrlExists(imageUrl);

		user.setProfileImageUrl(imageUrl);
		userRepository.save(user);
	}

	@Override
	public void deleteProfileImage() {
		User user = getCurrentAuthenticatedUser();
		if (user.getProfileImageUrl() != null) {
			user.setProfileImageUrl(null);
			userRepository.save(user);
		}
	}

	@Override
	public UserProfileDto getUserProfileDtoByUsername(String username) {
		User user = getUserByUsername(username);
		return new UserProfileDto(user.getUsername(), user.getProfileImageUrl());
	}

	private void checkForRequestBodyErrors(BindingResult result) {
		if (result.hasErrors()) {
			String errors = result.getAllErrors().stream()
				.map(ObjectError::getDefaultMessage)
				.collect(Collectors.joining("; "));

			throw new IllegalArgumentException(errors);
		}
	}
}
