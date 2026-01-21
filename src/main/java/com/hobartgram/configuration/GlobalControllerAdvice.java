package com.hobartgram.configuration;

import com.hobartgram.dto.UserProfileDto;
import com.hobartgram.service.UserService;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {

	private final UserService userService;

	GlobalControllerAdvice(UserService userService) {
		this.userService = userService;
	}

	@ModelAttribute("userProfile")
	public UserProfileDto addUserProfileDtoToModel() {
		try {
			return userService.getUserProfileDtoByUsername(userService.getCurrentAuthenticatedUser().getUsername());
		} catch (RuntimeException e) {
			return null;
		}
	}
}
