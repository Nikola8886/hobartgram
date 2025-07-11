package com.ey.esp.service;

import com.ey.esp.dto.LoginRequest;
import com.ey.esp.dto.RegisterRequest;
import jakarta.servlet.http.HttpServletRequest;

public interface UserService {	
	
	boolean loginUser(LoginRequest loginRequest, HttpServletRequest request);
	boolean registerUser(RegisterRequest registerRequest);
}
