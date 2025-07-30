package com.ey.esp.controller;

import com.ey.esp.entity.Post;
import com.ey.esp.service.PostService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.List;

@Controller
public class ComponentsReview {

	private final PostService postService;

	public ComponentsReview(PostService postService) {
		this.postService = postService;
	}

	@GetMapping("/home")
	public String homePage() {
		return "home";
	}

	@GetMapping("/")
	public String index(Model model, Principal principal) {
		List<Post> posts = postService.getAllPostsUnpaged();
		model.addAttribute("posts", posts);

		boolean isLoggedIn = true;
		model.addAttribute("isLoggedIn", isLoggedIn);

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
