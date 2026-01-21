package com.hobartgram.controller;

import com.hobartgram.dto.CommentRequest;
import com.hobartgram.entity.Comment;
import com.hobartgram.entity.Post;
import com.hobartgram.entity.User;
import com.hobartgram.repository.PostRepository;
import com.hobartgram.repository.UserRepository;
import com.hobartgram.service.CommentService;
import com.hobartgram.service.PostService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PageController {

	private final PostService postService;
	private final CommentService commentService;
	private final UserRepository userRepository;
	private final PostRepository postRepository;

	public PageController(PostService postService,
						  CommentService commentService,
						  UserRepository userRepository,
						  PostRepository postRepository) {
		this.postService = postService;
		this.commentService = commentService;
		this.userRepository = userRepository;
		this.postRepository = postRepository;
	}

	// === BASIC PAGES =======================================================

	@GetMapping("/")
	public String homeFeed(@RequestParam(name = "page", defaultValue = "0") int page,
						   @RequestParam(name = "size", defaultValue = "10") int size,
						   Model model) {

		Pageable pageable = PageRequest.of(page, size);
		Page<Post> postsPage = postService.getAllPosts(pageable);

		model.addAttribute("postsPage", postsPage);
		// userProfile is added globally via ControllerAdvice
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

	// === SINGLE POST + COMMENTS ===========================================

	/**
	 * View a single post and its comments.
	 */
	@GetMapping("/posts/{id}")
	public String viewPost(@PathVariable Integer id,
						   @RequestParam(name = "page", defaultValue = "0") int page,
						   @RequestParam(name = "size", defaultValue = "10") int size,
						   Model model) {

		Post post = postService.getPostById(id);
		Pageable pageable = PageRequest.of(page, size);
		Page<Comment> commentsPage = commentService.getAllCommentsFromPost(id, pageable);

		model.addAttribute("post", post);
		model.addAttribute("commentsPage", commentsPage);

		return "post-details";
	}

	/**
	 * Handle comment submission from the post-details page.
	 */
	@PostMapping("/comments/add")
	public String addComment(@Valid @ModelAttribute CommentRequest commentRequest,
							 BindingResult bindingResult,
							 RedirectAttributes redirectAttributes) {

		Integer postId = commentRequest.getPostId();
		if (postId == null) {
			redirectAttributes.addFlashAttribute(
				"flashMessage",
				"Could not determine which post to comment on."
			);
			return "redirect:/";
		}

		if (bindingResult.hasErrors()) {
			redirectAttributes.addFlashAttribute(
				"flashMessage",
				"Comment could not be added. Make sure it is not empty and under 500 characters."
			);
			return "redirect:/posts/" + postId;
		}

		commentService.createComment(commentRequest);
		redirectAttributes.addFlashAttribute("flashMessage", "Comment added successfully!");
		return "redirect:/posts/" + postId;
	}

	// === EDIT COMMENT (WEB) ===============================================

	@GetMapping("/comments/edit/{id}")
	public String showEditCommentForm(@PathVariable Integer id,
									  Model model,
									  RedirectAttributes redirectAttributes) {
		try {
			Comment comment = commentService.getCommentById(id);

			CommentRequest commentRequest = new CommentRequest();
			commentRequest.setPostId(comment.getPost().getId());
			commentRequest.setContent(comment.getContent());

			model.addAttribute("commentRequest", commentRequest);
			model.addAttribute("commentId", id);
			model.addAttribute("postId", comment.getPost().getId());

			return "edit-comment";
		} catch (Exception ex) {
			redirectAttributes.addFlashAttribute(
				"flashMessage",
				"Comment not found or you are not allowed to edit it."
			);
			return "redirect:/";
		}
	}

	@PostMapping("/comments/edit/{id}")
	public String handleEditComment(@PathVariable Integer id,
									@Valid @ModelAttribute("commentRequest") CommentRequest commentRequest,
									BindingResult bindingResult,
									RedirectAttributes redirectAttributes,
									Model model) {

		Integer postId = commentRequest.getPostId();

		if (postId == null) {
			redirectAttributes.addFlashAttribute(
				"flashMessage",
				"Could not determine which post to return to after editing."
			);
			return "redirect:/";
		}

		if (bindingResult.hasErrors()) {
			model.addAttribute("commentId", id);
			model.addAttribute("postId", postId);
			return "edit-comment";
		}

		try {
			commentService.updateComment(id, commentRequest);
			redirectAttributes.addFlashAttribute("flashMessage", "Comment updated successfully!");
		} catch (Exception ex) {
			redirectAttributes.addFlashAttribute(
				"flashMessage",
				"Could not update comment: " + ex.getMessage()
			);
		}

		return "redirect:/posts/" + postId;
	}

	// === DELETE COMMENT (WEB) =============================================

	@PostMapping("/comments/delete/{id}")
	public String deleteCommentFromWeb(@PathVariable Integer id,
									   RedirectAttributes redirectAttributes) {
		Integer postId = null;
		try {
			Comment comment = commentService.getCommentById(id);
			if (comment.getPost() != null) {
				postId = comment.getPost().getId();
			}

			commentService.deleteComment(id);
			redirectAttributes.addFlashAttribute("flashMessage", "Comment deleted successfully.");
		} catch (Exception ex) {
			redirectAttributes.addFlashAttribute(
				"flashMessage",
				"Could not delete comment: " + ex.getMessage()
			);
		}

		if (postId != null) {
			return "redirect:/posts/" + postId;
		}
		return "redirect:/";
	}

	// === USER POSTS PAGE ===================================================

	/**
	 * View all posts created by a given user (by username).
	 * URL pattern: /users/{username}/posts
	 */
	@GetMapping("/users/{username}/posts")
	public String viewUserPosts(@PathVariable String username,
								@RequestParam(name = "page", defaultValue = "0") int page,
								@RequestParam(name = "size", defaultValue = "10") int size,
								Model model) {

		User user = userRepository.findByUsername(username)
			.orElseThrow(() -> new EntityNotFoundException("User not found"));

		Pageable pageable = PageRequest.of(page, size);
		Page<Post> postsPage = postRepository.findByCreatedByOrderByCreatedAtDesc(user, pageable);// keeps type
		model.addAttribute("profileUser", user);
		model.addAttribute("postsPage", postsPage);

		return "user-posts";
	}
}
