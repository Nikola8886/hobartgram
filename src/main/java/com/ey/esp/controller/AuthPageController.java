package com.ey.esp.controller;

import com.ey.esp.dto.LoginRequest;
import com.ey.esp.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthPageController {

	private final UserService userService;

	public AuthPageController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/login")
	public String showLoginPage(Model model){
		model.addAttribute("loginRequest", new LoginRequest());
		return "login";
	}

	@PostMapping("/login-form")
	public String handleLogin(@Valid @ModelAttribute("loginRequest") LoginRequest loginRequest,
							  Model model, BindingResult result, HttpServletRequest request) {
		if (result.hasErrors()) {
			return "login";
		}
		try {
			userService.loginUser(loginRequest, result, request);
		} catch (RuntimeException e) {
			model.addAttribute("loginError", e.getMessage());
			return "login";
		}

		return "redirect:/check";
	}
}
