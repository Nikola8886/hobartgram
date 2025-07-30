package com.ey.esp.controller;

import com.ey.esp.service.PostService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@Controller
public class PageController {

	private final PostService postService;

	public PageController(PostService postService) {
		this.postService = postService;
	}

	@GetMapping("/home")
	public String homePage() {
		return "home";
	}

	@GetMapping("/")
	public String index(Model model, Principal principal) {
		model.addAttribute("posts", postService.getAllPostsUnpaged());
		return "index";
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
