package com.ey.esp.configuration;

import com.ey.esp.dto.UserProfileDto;
import com.ey.esp.service.UserService;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {

	private final UserService userService;

	GlobalControllerAdvice(UserService userService) {
		this.userService = userService;
	}

	@ModelAttribute("userProfile")
	public UserProfileDto addUserProfileDtoToModel(Model model) {
		try {
			UserProfileDto userProfile = userService.getUserProfileDtoByUsername(userService.getCurrentAuthenticatedUser().getUsername());
			return userProfile;
		} catch (RuntimeException e) {
			return null;
		}
	}
}
