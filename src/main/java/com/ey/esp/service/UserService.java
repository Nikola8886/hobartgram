package com.ey.esp.service;

import com.ey.esp.dto.LoginRequest;
import com.ey.esp.dto.PatchUserRequest;
import com.ey.esp.dto.RegisterRequest;
import com.ey.esp.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.validation.BindingResult;

import java.util.List;
import java.util.Optional;

public interface UserService {

	void loginUser(LoginRequest loginRequest, BindingResult result, HttpServletRequest request);

	void registerUser(RegisterRequest registerRequest, BindingResult result);

	Page<User> getAllUsers(Pageable pageable);

	User findUserById(Integer id);

	User patchUserById(Integer id, PatchUserRequest patchUserRequest, BindingResult result);

	void deleteUser(HttpServletRequest request);

	Optional<User> getUserByUsername(String username);

	Optional<User> getCurrentAuthenticatedUser();

	void checkForRequestBodyErrors(BindingResult result);
}
