package com.hobartgram.controller;

import com.hobartgram.dto.PostRequest;
import com.hobartgram.entity.Post;
import com.hobartgram.service.PostService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
public class PostPageController {

	private final PostService postService;

	public PostPageController(PostService postService) {
		this.postService = postService;
	}

	// ================= CREATE POST (WEB) =================

	/**
	 * Show form for creating a new post.
	 * URL used by header: /posts/new
	 */
	@GetMapping("/posts/new")
	public String showCreatePostForm(Model model) {
		if (!model.containsAttribute("postRequest")) {
			model.addAttribute("postRequest", new PostRequest());
		}
		return "create-post";
	}

	/**
	 * Handle creating a new post from the web form.
	 * Form action in create-post.html: POST /posts
	 */
	@PostMapping("/posts")
	public String handleCreatePost(
		@Valid @ModelAttribute("postRequest") PostRequest postRequest,
		BindingResult bindingResult,
		@RequestParam(name = "imageFile", required = false) MultipartFile imageFile,
		RedirectAttributes redirectAttributes,
		Model model
	) {
		// Basic validation
		if (postRequest.getContent() == null || postRequest.getContent().trim().isEmpty()) {
			bindingResult.rejectValue("content", "content.empty", "Post content cannot be empty");
		}

		if (bindingResult.hasErrors()) {
			model.addAttribute("postRequest", postRequest);
			return "create-post";
		}

		// ====== Handle optional image upload (same logic as original project) ======
		if (imageFile != null && !imageFile.isEmpty()) {
			try {
				String uploadRoot = System.getProperty("user.dir") + "/uploads/posts/";
				Files.createDirectories(Paths.get(uploadRoot));

				String originalName = imageFile.getOriginalFilename();
				String extension = "";
				if (originalName != null && originalName.contains(".")) {
					extension = originalName.substring(originalName.lastIndexOf("."));
				}

				String filename = "post_" + UUID.randomUUID() + extension;
				Path targetPath = Paths.get(uploadRoot, filename);
				Files.copy(imageFile.getInputStream(), targetPath);

				// This is what will be used in <img src="...">
				String publicPath = "/uploads/posts/" + filename;
				postRequest.setImageUrl(publicPath);

			} catch (IOException e) {
				e.printStackTrace();
				// optional: user-friendly error
				redirectAttributes.addFlashAttribute(
					"flashMessage",
					"Image upload failed, but your post was created without the image."
				);
			}
		}

		postService.createPost(postRequest);
		redirectAttributes.addFlashAttribute("flashMessage", "Post created successfully!");
		return "redirect:/";
	}

	// ================= EDIT POST (WEB) =================

	/**
	 * Show form for editing an existing post.
	 * URL: /posts/edit/{id}
	 * Reuses create-post.html
	 */
	@GetMapping("/posts/edit/{id}")
	public String showEditPostForm(
		@PathVariable Integer id,
		Model model,
		RedirectAttributes redirectAttributes
	) {
		try {
			Post post = postService.getPostById(id);

			PostRequest postRequest = new PostRequest();
			postRequest.setId(post.getId());
			postRequest.setContent(post.getContent());
			// keep existing image URL if present
			try {
				postRequest.setImageUrl(post.getImageUrl());
			} catch (Exception ignored) {
			}

			model.addAttribute("postRequest", postRequest);
			return "create-post";
		} catch (Exception ex) {
			redirectAttributes.addFlashAttribute("flashMessage", "Post not found or cannot be edited.");
			return "redirect:/";
		}
	}

	/**
	 * Handle updating an existing post from the web form.
	 * URL: POST /posts/edit/{id}
	 */
	@PostMapping("/posts/edit/{id}")
	public String handleEditPost(
		@PathVariable Integer id,
		@Valid @ModelAttribute("postRequest") PostRequest postRequest,
		BindingResult bindingResult,
		@RequestParam(name = "imageFile", required = false) MultipartFile imageFile,
		RedirectAttributes redirectAttributes,
		Model model
	) {
		if (postRequest.getContent() == null || postRequest.getContent().trim().isEmpty()) {
			bindingResult.rejectValue("content", "content.empty", "Post content cannot be empty");
		}

		if (bindingResult.hasErrors()) {
			model.addAttribute("postRequest", postRequest);
			return "create-post";
		}

		// Make sure we keep the correct ID
		postRequest.setId(id);

		// ====== Optional: allow changing the image on edit ======
		if (imageFile != null && !imageFile.isEmpty()) {
			try {
				String uploadRoot = System.getProperty("user.dir") + "/uploads/posts/";
				Files.createDirectories(Paths.get(uploadRoot));

				String originalName = imageFile.getOriginalFilename();
				String extension = "";
				if (originalName != null && originalName.contains(".")) {
					extension = originalName.substring(originalName.lastIndexOf("."));
				}

				String filename = "post_" + UUID.randomUUID() + extension;
				Path targetPath = Paths.get(uploadRoot, filename);
				Files.copy(imageFile.getInputStream(), targetPath);

				String publicPath = "/uploads/posts/" + filename;
				postRequest.setImageUrl(publicPath);

			} catch (IOException e) {
				e.printStackTrace();
				redirectAttributes.addFlashAttribute(
					"flashMessage",
					"Image upload failed, but your changes were saved."
				);
			}
		}
		// If no new image uploaded, postRequest.getImageUrl() will be whatever
		// came from the hidden field in the form (existing URL), and
		// PostServiceImpl.updatePost() only overwrites imageUrl if not blank.

		postService.updatePost(id, postRequest);

		redirectAttributes.addFlashAttribute("flashMessage", "Post updated successfully!");
		return "redirect:/";
	}

	// ================= DELETE POST (WEB) =================

	/**
	 * Delete from web.
	 * URL: POST /posts/delete/{id}
	 */
	@PostMapping("/posts/delete/{id}")
	public String deletePostFromWeb(
		@PathVariable Integer id,
		RedirectAttributes redirectAttributes
	) {
		postService.deletePost(id);
		redirectAttributes.addFlashAttribute("flashMessage", "Post deleted successfully.");
		return "redirect:/";
	}
}
