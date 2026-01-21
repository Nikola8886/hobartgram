package com.hobartgram.service;

import com.hobartgram.dto.LoginRequest;
import com.hobartgram.dto.PatchUserRequest;
import com.hobartgram.dto.RegisterRequest;
import com.hobartgram.dto.UserProfileDto;
import com.hobartgram.entity.UploadedFile;
import com.hobartgram.entity.User;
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
