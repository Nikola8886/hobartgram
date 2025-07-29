package com.ey.esp.service;

import com.ey.esp.dto.LoginRequest;
import com.ey.esp.dto.PatchUserRequest;
import com.ey.esp.dto.RegisterRequest;
import com.ey.esp.dto.UserProfileDto;
import com.ey.esp.entity.UploadedFile;
import com.ey.esp.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.validation.BindingResult;
import org.springframework.web.multipart.MultipartFile;

public interface UserService {

	void loginUser(LoginRequest loginRequest, BindingResult result, HttpServletRequest request);

	void registerUser(RegisterRequest registerRequest, BindingResult result);

	Page<User> getAllUsers(Pageable pageable);

	User findUserById(Integer id);

	User updateUserById(Integer id, PatchUserRequest patchUserRequest, BindingResult result);

	void deleteUser(HttpServletRequest request);

	User getUserByUsername(String username);

	User getCurrentAuthenticatedUser();

	String uploadAndSetProfileImage(MultipartFile file);

	Page<UploadedFile> getAllUploadedFiles(Pageable pageable);

	void updateProfileImage(String imageUrl);

	void deleteProfileImage();

	public UserProfileDto getUserProfileDtoByUsername(String username);
}
