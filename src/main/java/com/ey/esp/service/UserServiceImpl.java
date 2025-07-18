package com.ey.esp.service;

import com.ey.esp.dto.CustomResponse;
import com.ey.esp.dto.PatchUserRequest;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final AuthenticationManager authenticationManager;
	private final PasswordEncoder passwordEncoder;
	private final ModelMapper modelMapper;

	@Autowired
	public UserServiceImpl(UserRepository userRepository, AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder, ModelMapper modelMapper) {
		this.userRepository = userRepository;
		this.authenticationManager = authenticationManager;
		this.passwordEncoder = passwordEncoder;
		this.modelMapper = modelMapper;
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

			SecurityContextHolder.getContext().setAuthentication(authentication);

			HttpSession session = request.getSession(true);
			session.setAttribute(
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
		Optional<User> optionalUser = userRepository.findById(id);
		if (optionalUser.isEmpty())
			throw new EntityNotFoundException("User not found");
		User user = optionalUser.get();
		if (!user.getUsername().equals(SecurityContextHolder.getContext().getAuthentication().getName()))
			throw new AccessDeniedException("You cannot change another user's profile");

		modelMapper.map(patchUserRequest, user);
		userRepository.save(user);
		return user;
	}

	@Override
	public void deleteUser(HttpServletRequest request) {
		Optional<User> optionalUser = getCurrentAuthenticatedUser();
		if (optionalUser.isEmpty())
			throw new EntityNotFoundException("User not found");

		userRepository.deleteById(optionalUser.get().getId());
		HttpSession session = request.getSession(false);
		if (session != null) session.invalidate();

		SecurityContextHolder.clearContext();
	}

	@Override
	public Optional<User> getUserByUsername(String username) {
		return userRepository.findByUsername(username);
	}

	@Override
	public User getSelf() {
		return getCurrentAuthenticatedUser()
			.orElseThrow(() -> new IllegalStateException("Could not find current user, try logging in again"));
	}

	@Override
	public Optional<User> getCurrentAuthenticatedUser() {
		return userRepository.findByUsername(SecurityContextHolder.getContext().getAuthentication().getName());
	}

	public void checkForRequestBodyErrors(BindingResult result) {
		if (result.hasErrors()) {
			String errors = result.getAllErrors().stream()
				.map(ObjectError::getDefaultMessage)
				.collect(Collectors.joining("; "));

			throw new IllegalArgumentException(errors);
		}
	}
}
