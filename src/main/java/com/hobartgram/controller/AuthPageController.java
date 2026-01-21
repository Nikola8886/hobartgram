package com.hobartgram.controller;

import com.hobartgram.dto.LoginRequest;
import com.hobartgram.dto.RegisterRequest;
import com.hobartgram.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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
	public String showLoginPage(Model model, Authentication authentication) {
		if (authentication != null && authentication.isAuthenticated()) {
			return "redirect:/";
		}
		model.addAttribute("loginRequest", new LoginRequest());
		return "login";
	}

	@PostMapping("/login-form")
	public String handleLogin(@Valid @ModelAttribute("loginRequest") LoginRequest loginRequest,
							  BindingResult result, Model model, HttpServletRequest request) {
		try {
			userService.loginUser(loginRequest, result, request);
		} catch (RuntimeException e) {
			model.addAttribute("loginError", e.getMessage());
			return "login";
		}

		return "redirect:/";
	}

	@GetMapping("/register")
	public String showRegisterPage(Model model, Authentication authentication) {
		if (authentication != null && authentication.isAuthenticated()) {
			return "redirect:/";
		}
		model.addAttribute("registerRequest", new RegisterRequest());
		return "register";
	}

	@PostMapping("/register-form")
	public String handleRegister(@Valid @ModelAttribute("registerRequest") RegisterRequest registerRequest,
								 BindingResult result, Model model) {
		try {
			userService.registerUser(registerRequest, result);
		} catch (RuntimeException e) {
			model.addAttribute("registerError", e.getMessage());
			return "register";
		}

		return "redirect:/";
	}

	@PostMapping("/logout")
	public String logoutUser(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		if (session != null) {
			session.invalidate();
		}
		SecurityContextHolder.clearContext();

		return "redirect:/";
	}

}
