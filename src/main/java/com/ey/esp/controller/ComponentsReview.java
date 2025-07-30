package com.ey.esp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ComponentsReview {

	@GetMapping("/")
	public String indexPage() {
		return "index";
	}

	@GetMapping("/home")
	public String homePage() {
		return "home";
	}

	@GetMapping("/about")
	public String aboutPage() {
		return "about";
	}

	@GetMapping("/contact")
	public String contactPage() {
		return "contact";
	}
}
