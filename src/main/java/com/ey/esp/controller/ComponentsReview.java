package com.ey.esp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ComponentsReview {

	@GetMapping("/check")
	public String homePage() {
		return "home";  // Thymeleaf looks for resources/templates/home.html
	}
}
