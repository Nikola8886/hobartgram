package com.ey.esp.service;

import com.ey.esp.dto.LoginRequest;
import com.ey.esp.dto.PatchUserRequest;
import com.ey.esp.dto.RegisterRequest;
import com.ey.esp.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface UserService {

	void loginUser(LoginRequest loginRequest, HttpServletRequest request);

	void registerUser(RegisterRequest registerRequest);

	Page<User> getAllUsers(Pageable pageable);

	Optional<User> findUserById(Integer id);

	Optional<User> patchUserById(Integer id, PatchUserRequest patchUserRequest);

	void deleteUser(HttpServletRequest request);

	Optional<User> getUserByUsername(String username);

	Optional<User> getCurrentAuthenticatedUser();
}
